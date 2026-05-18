# Mahila Shakti Unnati - API Reference & Quick Reference

## 📖 Complete API Reference

### **MemberViewModel API**

```kotlin
class MemberViewModel(private val memberRepository: MemberRepository) : ViewModel()
```

#### Properties

| Property | Type | Description | Example |
|----------|------|-------------|---------|
| `allMembers` | `StateFlow<List<Member>>` | Real-time stream of all members | See [Usage](#) |
| `uiMessages` | `SharedFlow<String>` | User-facing messages | "Member added successfully" |

#### Methods

##### `addMember(name: String, phone: String, photoUri: String? = null): Unit`
**Purpose:** Register a new member to the group

**Parameters:**
- `name` (String, Required): Member's full name
- `phone` (String, Required): Contact phone number
- `photoUri` (String?, Optional): URL or path to member's photo

**Behavior:**
- Validates non-empty name and phone
- Emits message on failure
- Launches DB insert in viewModelScope
- StateFlow emits updated list on success

**Error Cases:**
- "Member name and phone are required." (validation)
- "Could not add member. Please try again." (database)

**Example:**
```kotlin
memberViewModel.addMember(
    name = "Priya Sharma",
    phone = "9876543210",
    photoUri = "content://media/external/images/media/1"
)
```

---

##### `updateMember(member: Member): Unit`
**Purpose:** Modify existing member details

**Parameters:**
- `member` (Member): Updated member object with all fields

**Behavior:**
- Launches DB update operation
- No validation (use before calling)
- Emits message on failure

**Error Cases:**
- "Could not update member."

---

##### `deleteMember(member: Member): Unit`
**Purpose:** Remove member and cascade-delete related data

**Parameters:**
- `member` (Member): Member to delete

**Behavior:**
- Triggers CASCADE DELETE
- Deletes all member's savings
- Deletes all member's loans
- Updates allMembers StateFlow

**Error Cases:**
- "Could not delete member."

---

##### `suspend getMemberById(id: Long): Member?`
**Purpose:** Retrieve specific member by ID

**Parameters:**
- `id` (Long): Member ID to fetch

**Returns:** `Member?` (null if not found)

**Behavior:**
- Suspending function (use in coroutine)
- Queries from database

**Example:**
```kotlin
viewModelScope.launch {
    val member = memberViewModel.getMemberById(1L)
    if (member != null) {
        // Use member
    }
}
```

---

### **SavingsViewModel API**

```kotlin
class SavingsViewModel(private val savingsRepository: SavingsRepository) : ViewModel()
```

#### Properties

| Property | Type | Description |
|----------|------|-------------|
| `allSavings` | `StateFlow<List<Savings>>` | All savings records |
| `totalSavings` | `StateFlow<Double>` | Sum of "Paid" savings only |
| `uiMessages` | `SharedFlow<String>` | Error/success messages |

#### Methods

##### `addSavings(memberId: Long, amount: Double, date: Long, status: String): Unit`
**Purpose:** Record a new savings transaction

**Parameters:**
- `memberId` (Long, Required): Member ID
- `amount` (Double, Required): Savings amount (₹)
- `date` (Long, Required): Transaction timestamp
- `status` (String, Required): "Paid" or "Pending"

**Validation:**
- `amount > 0` ✓
- `memberId > 0` ✓

**Error Cases:**
- "Amount must be greater than zero"
- "Invalid member ID"
- "Could not add savings entry."

**Example:**
```kotlin
savingsViewModel.addSavings(
    memberId = 1L,
    amount = 1000.0,
    date = System.currentTimeMillis(),
    status = "Paid"
)
```

---

##### `getTotalSavingsByMember(savingsList: List<Savings>): Double`
**Purpose:** Calculate total saved by specific member

**Parameters:**
- `savingsList` (List, Items): Member's savings records

**Returns:** `Double` - Sum of "Paid" status amounts only

**Logic:**
```
totalSavings = Σ amount where status = "Paid"
```

**Example:**
```kotlin
val memberSavings = savingsViewModel.getSavingsByMember(1L).value
val total = savingsViewModel.getTotalSavingsByMember(memberSavings)
// total = ₹2,500 (if had "Paid" entries)
```

---

##### `updateSavings(savings: Savings): Unit`
**Purpose:** Modify savings record

**Parameters:**
- `savings` (Savings): Updated record

---

##### `deleteSavings(savings: Savings): Unit`
**Purpose:** Remove savings entry

---

##### `validateSavings(amount: Double, memberId: Long): ValidationResult`
**Purpose:** Validate savings before insertion

**Returns:** 
```kotlin
data class ValidationResult(
    val isValid: Boolean,
    val message: String
)
```

**Example:**
```kotlin
val result = savingsViewModel.validateSavings(0.0, 1L)
// result.isValid = false
// result.message = "Amount must be greater than zero"
```

---

### **LoanViewModel API**

```kotlin
class LoanViewModel(private val loanRepository: LoanRepository) : ViewModel()
```

#### Properties

| Property | Type | Description |
|----------|------|-------------|
| `allLoans` | `StateFlow<List<Loan>>` | All loan records |
| `totalOutstandingLoans` | `StateFlow<Double>` | Outstanding amount sum |
| `totalLoanValue` | `StateFlow<Double>` | Total principal sum |
| `uiMessages` | `SharedFlow<String>` | Messages |

#### Methods

##### `addLoan(memberId: Long, principal: Double, interestRate: Double, timePeriod: Int): Unit`
**Purpose:** Create new loan for member

**Parameters:**
- `memberId` (Long, Required): Member ID
- `principal` (Double, Required): Loan amount (₹)
- `interestRate` (Double, Required): Annual interest %
- `timePeriod` (Int, Required): Duration in months

**Validation Chain:**
```
1. memberId > 0 ✓
2. principal > 0 ✓
3. 0 ≤ interestRate ≤ 100 ✓
4. 1 ≤ timePeriod ≤ 360 ✓
5. Member has no unpaid loans ✓ (CRITICAL)
```

**Error Cases:**
- "Invalid member ID"
- "Principal amount must be greater than zero"
- "Interest rate cannot be negative"
- "Interest rate cannot exceed 100%"
- "Time period must be at least 1 month"
- "Time period cannot exceed 30 years (360 months)"
- "Member already has unpaid loan."
- "Could not add loan."

**Example:**
```kotlin
loanViewModel.addLoan(
    memberId = 1L,
    principal = 10000.0,
    interestRate = 12.0,
    timePeriod = 12
)
```

---

##### `calculateTotalWithInterest(loan: Loan): Double`
**Purpose:** Compute total amount including interest

**Formula:**
```
Total = Principal + (Principal × Rate% × Time) / 100
SI = (P × R × T) / 100
```

**Returns:** `Double` - Total repayment amount

**Example:**
```kotlin
val loan = Loan(principal = 10000.0, interestRate = 12.0, timePeriod = 12, ...)
val total = loanViewModel.calculateTotalWithInterest(loan)
// Returns: 11,200.0
//   SI = (10,000 × 12 × 1) / 100 = 1,200
//   Total = 10,000 + 1,200 = 11,200
```

---

##### `calculateMonthlyPayment(loan: Loan): Double`
**Purpose:** Calculate EMI (Equal Monthly Installment)

**Formula:**
```
EMI = Total Amount / Number of Months
```

**Returns:** `Double` - Monthly payment amount

**Example:**
```kotlin
val loan = Loan(principal = 10000.0, interestRate = 12.0, timePeriod = 12, ...)
val emi = loanViewModel.calculateMonthlyPayment(loan)
// Returns: 933.33
//   Total = 11,200
//   EMI = 11,200 / 12 = 933.33
```

---

##### `getTotalOutstandingByMember(memberLoans: List<Loan>): Double`
**Purpose:** Calculate outstanding amount for member

**Filter:** Only unpaid loans

**Returns:** `Double` - Total outstanding with interest

**Example:**
```kotlin
val memberLoans = listOf(
    Loan(principal = 10000.0, isPaid = false, ...), // Count
    Loan(principal = 5000.0, isPaid = true, ...)    // Skip
)
val outstanding = loanViewModel.getTotalOutstandingByMember(memberLoans)
// Returns: 11,200 (from first loan only)
```

---

##### `markLoanAsPaid(loan: Loan): Unit`
**Purpose:** Update loan status to paid

**Behavior:**
- Creates copy with `isPaid = true`
- Updates in database
- Outstanding totals recalculate
- StateFlow emits change

**Example:**
```kotlin
loanViewModel.markLoanAsPaid(loan)
```

---

##### `updateLoan(loan: Loan): Unit`
**Purpose:** Modify loan details

---

##### `deleteLoan(loan: Loan): Unit`
**Purpose:** Remove loan record

---

##### `validateLoan(principal: Double, interestRate: Double, timePeriod: Int, memberId: Long): LoanValidationResult`
**Purpose:** Comprehensive loan validation

**Returns:**
```kotlin
data class LoanValidationResult(
    val isValid: Boolean,
    val message: String
)
```

---

### **Data Classes**

#### Member
```kotlin
@Entity(tableName = "members")
data class Member(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val phone: String,
    val photoUri: String?  // nullable for optional photo
)
```

#### Savings
```kotlin
@Entity(tableName = "savings")
data class Savings(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val memberId: Long,           // FK to members
    val amount: Double,           // Amount saved
    val date: Long,              // Unix timestamp
    val status: String           // "Paid" or "Pending"
)
```

#### Loan
```kotlin
@Entity(tableName = "loans")
data class Loan(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val memberId: Long,           // FK to members
    val principal: Double,        // Loan amount
    val interestRate: Double,     // % per annum
    val timePeriod: Int,         // Months (1-360)
    val isPaid: Boolean          // Payment status
)
```

#### ValidationResult
```kotlin
data class ValidationResult(
    val isValid: Boolean,
    val message: String
)
```

#### LoanValidationResult
```kotlin
data class LoanValidationResult(
    val isValid: Boolean,
    val message: String
)
```

---

## 🎯 Quick Reference Cards

### **Card 1: Add Member Quick Start**

```kotlin
// Step 1: Get reference
val memberViewModel: MemberViewModel = /* from factory */

// Step 2: Call function
memberViewModel.addMember(
    name = "Priya",
    phone = "9876543210",
    photoUri = null  // Optional
)

// Step 3: Collect updates
val members by memberViewModel.allMembers.collectAsState()
// members now contains Priya

// Step 4: Handle messages
LaunchedEffect(Unit) {
    memberViewModel.uiMessages.collect { message ->
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
}
```

---

### **Card 2: Add Loan with Full Example**

```kotlin
// Scenario: Add loan to Priya (ID=1)
// ₹10,000 at 12% for 12 months

val loanViewModel: LoanViewModel = /* from factory */

// Step 1: Validate (optional, but recommended)
val validation = loanViewModel.validateLoan(
    principal = 10000.0,
    interestRate = 12.0,
    timePeriod = 12,
    memberId = 1L
)

if (!validation.isValid) {
    // Show error: validation.message
    return
}

// Step 2: Add loan
loanViewModel.addLoan(
    memberId = 1L,
    principal = 10000.0,
    interestRate = 12.0,
    timePeriod = 12
)

// Step 3: Listen for messages
LaunchedEffect(Unit) {
    loanViewModel.uiMessages.collect { message ->
        if (message.contains("unpaid")) {
            // Member has existing loan
        } else if (message.contains("success")) {
            // Loan added
        }
    }
}

// Step 4: Access updated data
val allLoans by loanViewModel.allLoans.collectAsState()
val outstanding by loanViewModel.totalOutstandingLoans.collectAsState()

// Calculate details
val totalAmount = loanViewModel.calculateTotalWithInterest(loan)   // 11,200
val monthlyPayment = loanViewModel.calculateMonthlyPayment(loan)   // 933.33
```

---

### **Card 3: Dashboard Calculation Flow**

```kotlin
// Dashboard needs to show totals

// Source 1: Member Count
val members by memberViewModel.allMembers.collectAsState()
val totalMembers = members.size

// Source 2: Total Savings
val totalSavings by savingsViewModel.totalSavings.collectAsState()
// Already filtered to "Paid" status

// Source 3: Outstanding Loans
val outstanding by loanViewModel.totalOutstandingLoans.collectAsState()
// Already computed with interest

// Source 4: Member Breakdown
val memberSummaries = members.map { member ->
    val savings = savingsViewModel.getTotalSavingsByMember(
        savingsViewModel.getSavingsByMember(member.id).value
    )
    val loans = loanViewModel.getTotalOutstandingByMember(
        loanViewModel.getLoansByMember(member.id).value
    )
    Triple(member.name, savings, loans)
}

// Display
Spacer(16.dp)
Card {
    Text("Total Members: $totalMembers")
    Text("Total Savings: ₹${totalSavings}")
    Text("Outstanding Loans: ₹${outstanding}")
}
```

---

### **Card 4: Search Implementation**

```kotlin
// In Composable
var searchQuery by remember { mutableStateOf("") }
val members by memberViewModel.allMembers.collectAsState()

// Filter logic
val filteredMembers = members.filter {
    it.name.contains(searchQuery.trim(), ignoreCase = true) ||
    it.phone.contains(searchQuery.trim())
}

// UI
Column {
    // Search input
    OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        label = { Text("Search Members") }
    )
    
    // Results
    if (filteredMembers.isEmpty()) {
        Text(if (members.isEmpty()) 
            "No members added." 
        else 
            "No members found."
        )
    } else {
        LazyColumn {
            items(filteredMembers) { member ->
                MemberCard(member)
            }
        }
    }
}
```

---

### **Card 5: Mark Loan as Paid**

```kotlin
val loanViewModel: LoanViewModel = /* from factory */
val loan: Loan = /* get loan to mark paid */

// Mark as paid
loanViewModel.markLoanAsPaid(loan)

// Listen for confirmation
LaunchedEffect(Unit) {
    loanViewModel.uiMessages.collect { message ->
        if (!message.contains("Could not")) {
            // Successfully marked paid
            // Update UI
        }
    }
}

// Check updated status
val updatedLoans by loanViewModel.allLoans.collectAsState()
val isPaid = updatedLoans.find { it.id == loan.id }?.isPaid ?: false

// Outstanding amount will auto-recalculate
val outstanding by loanViewModel.totalOutstandingLoans.collectAsState()
// Now reduced by this loan's amount
```

---

### **Card 6: Share Financial Summary**

```kotlin
// Build summary string
val summary = buildString {
    append("Financial Summary - Mahila Shakti Unnati\n\n")
    append("Total Savings: ₹${formatAsCurrency(totalSavings)}\n")
    append("Total Outstanding Loans: ₹${formatAsCurrency(outstanding)}\n\n")
    append("Member Breakdown:\n")
    memberSummaries.forEach { (name, savings, loans) ->
        append("- $name: Savings ₹${formatAsCurrency(savings)}, Loans ₹${formatAsCurrency(loans)}\n")
    }
}

// Share options

// Option 1: WhatsApp
val intent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_TEXT, summary)
    setPackage("com.whatsapp")
}
context.startActivity(intent)

// Option 2: Generic share
val intent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
    putExtra(Intent.EXTRA_TEXT, summary)
}
context.startActivity(Intent.createChooser(intent, "Share Summary"))

// Option 3: Copy to clipboard
val clipboardManager = LocalClipboardManager.current
clipboardManager.setText(AnnotatedString(summary))
```

---

## 📊 Calculation Quick Reference

### **Loan Interest Calculation**

| Scenario | Formula | Example | Result |
|----------|---------|---------|--------|
| Simple Interest | SI = (P × R × T) / 100 | (10,000 × 12 × 1) / 100 | 1,200 |
| Total Amount | Total = P + SI | 10,000 + 1,200 | 11,200 |
| Monthly Payment | EMI = Total / Months | 11,200 / 12 | 933.33 |

### **Savings Totals**

| Condition | Included? | Notes |
|-----------|-----------|-------|
| Paid Savings | ✓ Yes | Counted in total |
| Pending Savings | ✗ No | Excluded from total |
| Any amount > 0 | ✓ Yes | No minimum |

### **Outstanding Loans**

| Status | Included? | Uses |
|--------|-----------|------|
| isPaid = false | ✓ Yes | Counted in outstanding |
| isPaid = true | ✗ No | Excluded from outstanding |
| With Interest | ✓ Yes | P + Interest calculated |

---

## 🔗 State Flow Mapping

```kotlin
// UI State → ViewModel → DB → Flow → StateFlow → UI

// Add Member Flow
addMember() 
  ↓ viewModelScope
  ↓ memberRepository.insert()
  ↓ memberDao.insert()
  ↓ Room ORM → SQLite
  ↓ memberDao.getAllMembers() emits Flow
  ↓ ViewModel converts: Flow.stateIn()
  ↓ allMembers StateFlow updated
  ↓ UI via collectAsState()
  ↓ Component recomposes
```

---

## 🚨 Error Handling Patterns

### **Pattern 1: Validation Error**
```kotlin
if (amount <= 0) {
    _uiMessages.emit("Amount must be greater than zero")
    return@launch  // Exit early
}
```

### **Pattern 2: Database Error**
```kotlin
runCatching {
    memberRepository.insert(member)
}.onFailure {
    _uiMessages.emit("Could not add member. Please try again.")
}
```

### **Pattern 3: Business Rule Error**
```kotlin
if (loanRepository.hasUnpaidLoans(memberId)) {
    _uiMessages.emit("Member already has unpaid loan.")
    return@launch
}
```

---

## 📱 UI State Patterns

### **Pattern 1: Remember State**
```kotlin
// Local, ephemeral
var searchQuery by remember { mutableStateOf("") }
```

### **Pattern 2: Collect StateFlow**
```kotlin
// Persistent, reactive
val members by memberViewModel.allMembers.collectAsState()
```

### **Pattern 3: Handle Messages**
```kotlin
// One-time events
LaunchedEffect(Unit) {
    viewModel.uiMessages.collect { message ->
        // Show toast
    }
}
```

---

## 🎯 Testing Hints

### **Mock MemberViewModel**
```kotlin
val mockData = listOf(
    Member(1, "Priya", "9876543210", null),
    Member(2, "Anjali", "9123456789", null)
)

val mockViewModel = mockk<MemberViewModel> {
    every { allMembers } returns MutableStateFlow(mockData)
}
```

### **Verify Call**
```kotlin
verify {
    memberViewModel.addMember("Priya", "9876543210", null)
}
```

---

**Last Updated:** May 6, 2026  
**API Version:** 1.0  
**Kotlin Version:** 1.9.24  
**Compose Version:** Latest BOM


