# Loan Payment Feature - Implementation Guide

## File Structure

### Data Layer

#### `data/LoanPayment.kt`
```kotlin
@Entity(tableName = "loan_payments",
    indices = [Index(value = ["loanId"])],
    foreignKeys = [ForeignKey(...)])
data class LoanPayment(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val loanId: Long,
    val amount: Double,
    val date: Long,
    val notes: String = ""
)
```

#### `data/LoanPaymentDao.kt`
- `addPayment()` - Insert new payment
- `updatePayment()` - Modify payment record
- `deletePayment()` - Remove payment
- `getPaymentsForLoan(loanId)` - Retrieve all payments for a loan (Flow)
- `getTotalPaidForLoan(loanId)` - Get sum of all payments (Flow)
- `deletePaymentsForLoan(loanId)` - Cascade delete

#### `data/LoanPaymentRepository.kt`
- Wraps DAO methods with business logic
- Handles data transformation
- Provides reactive interfaces

### Presentation Layer

#### `MainActivity.kt - LoanPaymentDetailsDialog`
```kotlin
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LoanPaymentDetailsDialog(
    loan: Loan,
    memberName: String,
    loanViewModel: LoanViewModel,
    onDismiss: () -> Unit
)
```

Features:
- Displays loan details in a card
- Shows payment progress with visual indicator
- Allows adding new payments
- Lists payment history
- Responsive scrollable layout

#### `MainActivity.kt - LoansTab Updates`
- Added `showPaymentDialog` state
- Added `selectedLoanForPayment` state
- Integrated payment dialog into tab

#### `MainActivity.kt - LoanCard Updates`
- Added `onPayment` callback parameter
- Added payment button to card
- Maintains existing functionality

### ViewModel Layer

#### `data/viewmodel/LoanViewModel.kt`
```kotlin
class LoanViewModel(
    private val loanRepository: LoanRepository,
    private val loanPaymentRepository: LoanPaymentRepository? = null
)
```

Methods:
- `addPayment(loanId, amount, notes)` - Validates and records payment
- `deletePayment(paymentId, loanId)` - Removes payment record
- `getPaymentsForLoan(loanId)` - Retrieves payment flow
- `getTotalPaidForLoan(loanId)` - Calculates total paid

### Database Layer

#### `data/MicroFinanceDatabase.kt`
```kotlin
@Database(
    entities = [Member::class, Savings::class, Loan::class, LoanPayment::class],
    version = 2,
    exportSchema = false
)
```

Changes:
- Added LoanPayment entity
- Incremented version to 2
- Added loanPaymentDao() function

## Key Calculations

### Total Interest
```kotlin
val totalWithInterest = principal + (principal * interestRate * timePeriod / 100)
```

### Paid Amount
```kotlin
val totalPaid = payments.sumOf { it.amount }
```

### Remaining Balance
```kotlin
val remainingAmount = totalWithInterest - totalPaid
```

### Payment Percentage
```kotlin
val percentage = (totalPaid / totalWithInterest) * 100
```

## State Management

### Dialog State Variables
```kotlin
val payments by loanViewModel.getPaymentsForLoan(loan.id)
    .collectAsState(initial = emptyList())

val totalPaid by loanViewModel.getTotalPaidForLoan(loan.id)
    .collectAsState(initial = 0.0)

var paymentAmount by remember { mutableStateOf("") }
var paymentNotes by remember { mutableStateOf("") }
```

## UI Layout Structure

```
AlertDialog(
    Title: " Loan Payment Details - [Member Name]"
    
    Content:
    ├──  Loan Details Card
    │   ├── Principal Amount
    │   ├── Interest Rate
    │   ├── Duration
    │   └── Total with Interest
    │
    ├──  Payment Progress Card
    │   ├── Total Paid
    │   ├── Progress Bar (LinearProgressIndicator)
    │   ├── Payment Percentage
    │   └── Remaining Balance
    │
    ├── ➕ Add Payment Card
    │   ├── Payment Amount Input
    │   ├── Notes Input (Optional)
    │   └── Add Payment Button
    │
    └──  Payment History Card (if payments exist)
        └── List of Payment Cards
            ├── Amount + Date/Time
            └── Notes (if any)
    
    Buttons:
    └── Close Button
)
```

## Data Flow Diagram

```
User Action
    ↓
LoanCard Payment Button Click
    ↓
Set selectedLoanForPayment
    ↓
Show LoanPaymentDetailsDialog
    ↓
Dialog Queries:
├── loanViewModel.getPaymentsForLoan(loan.id) → CollectAsState
└── loanViewModel.getTotalPaidForLoan(loan.id) → CollectAsState
    ↓
Display:
├── Calculated totals
├── Payment history
└── Payment form
    ↓
User Enters Payment
    ↓
Click "Add Payment"
    ↓
loanViewModel.addPayment(...)
    ↓
loanPaymentRepository.addPayment(...)
    ↓
loanPaymentDao.addPayment(...)
    ↓
UPDATE loan_payments TABLE
    ↓
Flow emissions trigger recomposition
    ↓
UI updates automatically
```

## Validation Logic

### Payment Validation
```kotlin
fun addPayment(loanId: Long, amount: Double, notes: String) {
    if (loanPaymentRepository == null) {
        emit("Payment system not initialized")
        return
    }
    if (amount <= 0) {
        emit("Payment amount must be greater than zero")
        return
    }
    // Add payment...
}
```

### Button Enable/Disable Logic
```kotlin
enabled = paymentAmount.isNotBlank() 
    && (paymentAmount.toDoubleOrNull() ?: 0.0) > 0
```

## Reactive Programming

### Flow Usage
```kotlin
fun getPaymentsForLoan(loanId: Long) = if (loanPaymentRepository != null) {
    loanPaymentRepository.getPaymentsForLoan(loanId)
} else {
    flowOf(emptyList())
}

fun getTotalPaidForLoan(loanId: Long) = if (loanPaymentRepository != null) {
    loanPaymentRepository.getTotalPaidForLoan(loanId)
} else {
    flowOf(0.0)
}
```

### Collection in Compose
```kotlin
val payments by loanViewModel.getPaymentsForLoan(loan.id)
    .collectAsState(initial = emptyList())
```

## Error Handling

- Validates payment amount > 0
- Checks repository initialization
- Catches database exceptions
- Shows user-friendly messages via Toast

## Performance Considerations

### Database Queries
- Indexed on `loanId` for fast retrieval
- Aggregate function for total calculation (efficient)
- Flow-based for reactive updates

### UI Performance
- Scrollable layout for large payment histories
- LazyColumn for payment list rendering
- Efficient recomposition on data changes

## Testing Checklist

- [ ] Add payment with valid amount
- [ ] Add payment with notes
- [ ] View payment history
- [ ] Verify calculations are correct
- [ ] Test delete loan (cascade delete payments)
- [ ] Test with multiple loans
- [ ] Verify offline behavior
- [ ] Test with large payment histories

## Future Enhancements

### Payment Scheduling
```kotlin
data class PaymentSchedule(
    val loanId: Long,
    val scheduledDate: Long,
    val amount: Double,
    val status: String // PENDING, PAID, OVERDUE
)
```

### Payment Analytics
```kotlin
fun getPaymentStats(loanId: Long): Flow<PaymentStats> {
    // Average payment amount
    // Payment frequency
    // Days to completion projection
}
```

### Reminders
```kotlin
fun setupPaymentReminders(loanId: Long, daysBeforeDue: Int)
```

## Integration Points

### With Existing Code
- Uses existing LoanViewModel
- Integrates with LoansTab
- Works with LoanCard
- Compatible with existing member/loan structure

### Database Integrity
- Foreign key constraints to Loan table
- Cascade delete on loan deletion
- Indexed queries for performance

## Permissions & Security

- No additional permissions required
- Data stored locally in Room database
- No cloud sync (local only)
- User data isolated per app instance

## Configuration

### Build Configuration
```gradle
// No new dependencies required
// Uses existing:
// - Room (database)
// - Compose Material 3 (UI)
// - Kotlin Coroutines (async)
```

### Database Configuration
- Version: 2
- Type: SQLite (via Room)
- Export Schema: false (no versioning file)

## Version History

### v2.0 (Current)
- Added LoanPayment entity
- Added payment tracking
- Added payment dialog
- Updated database to version 2

### v1.0 (Previous)
- Basic loan management
- No payment tracking

## Summary

The Loan Payment feature provides:
✅ Complete payment tracking
✅ Payment history with timestamps
✅ Automatic balance calculations
✅ User-friendly UI
✅ Reactive data flow
✅ Data validation
✅ Database integrity

All implemented with modern Android architecture patterns.
