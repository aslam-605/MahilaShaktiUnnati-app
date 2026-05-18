# Mahila Shakti Unnati - Project Summary

## 📱 Project Overview
**Mahila Shakti Unnati** is a comprehensive **Microfinance Management Android Application** designed to help women's self-help groups (SHGs) manage their financial operations. The app provides tools for tracking members, recording savings, managing loans, and generating financial summaries.

**Target Users:** Women's self-help groups, microfinance institutions, and financial administrators

**Technology Stack:**
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Modern declarative UI)
- **Architecture:** MVVM (Model-View-ViewModel)
- **Database:** Android Room (SQLite with Kotlin Flow support)
- **Version Support:** Android 7.0+ (API 24 - API 36)
- **Build System:** Gradle (Kotlin DSL)

---

## 🏗️ Project Architecture

### Architecture Pattern: MVVM + Repository Pattern

```
┌─────────────────────────────────────────────────────────────┐
│                     UI Layer (Compose)                      │
│  ┌──────────────┬──────────────────┬──────────────────┐    │
│  │ Dashboard    │  Members Tab     │    Loans Tab     │    │
│  └──────────────┴──────────────────┴──────────────────┘    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                   ViewModel Layer                           │
│  ┌──────────────┬──────────────────┬──────────────────┐    │
│  │ MemberVM     │  SavingsVM       │   LoanVM         │    │
│  └──────────────┴──────────────────┴──────────────────┘    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│              Repository Layer (Data Access)                 │
│  ┌──────────────┬──────────────────┬──────────────────┐    │
│  │MemberRepo    │  SavingsRepo     │   LoanRepo       │    │
│  └──────────────┴──────────────────┴──────────────────┘    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                   DAO Layer (Room Database)                 │
│  ┌──────────────┬──────────────────┬──────────────────┐    │
│  │MemberDao     │  SavingsDao      │   LoanDao        │    │
│  └──────────────┴──────────────────┴──────────────────┘    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│            SQLite Database (Room Persistence)               │
│  ┌──────────────┬──────────────────┬──────────────────┐    │
│  │members table │  savings table   │  loans table     │    │
│  └──────────────┴──────────────────┴──────────────────┘    │
└─────────────────────────────────────────────────────────────┘
```

---

## 📊 Data Models

### 1. **Member Entity**
Represents a member of the self-help group.

| Field     | Type    | Description           | Constraints        |
|-----------|---------|----------------------|-------------------|
| `id`      | Long    | Unique identifier    | Auto-generated PK |
| `name`    | String  | Member's name        | Required          |
| `phone`   | String  | Contact number       | Required          |
| `photoUri`| String? | Profile photo URL    | Optional          |

**Database Table:** `members`

---

### 2. **Savings Entity**
Tracks savings records for each member.

| Field      | Type    | Description        | Constraints                    |
|------------|---------|-------------------|--------------------------------|
| `id`       | Long    | Unique identifier  | Auto-generated PK              |
| `memberId` | Long    | Reference to Member| Foreign Key (CASCADE delete)    |
| `amount`   | Double  | Savings amount (₹) | Must be > 0                   |
| `date`     | Long    | Transaction date   | Unix timestamp                 |
| `status`   | String  | Payment status     | "Paid", "Pending"             |

**Database Table:** `savings`
**Indexes:** `memberId` for fast lookups
**Foreign Key Constraint:** CASCADE delete on member deletion

---

### 3. **Loan Entity**
Records loan transactions for members.

| Field        | Type    | Description          | Constraints                    |
|--------------|---------|---------------------|--------------------------------|
| `id`         | Long    | Unique identifier    | Auto-generated PK              |
| `memberId`   | Long    | Reference to Member  | Foreign Key (CASCADE delete)    |
| `principal`  | Double  | Loan amount (₹)      | Must be > 0                   |
| `interestRate`| Double | Interest % per annum | 0-100%                        |
| `timePeriod` | Int     | Duration in months   | 1-360 months (1-30 years)     |
| `isPaid`     | Boolean | Repayment status     | true = Paid, false = Outstanding |

**Database Table:** `loans`
**Indexes:** `memberId` for fast lookups
**Foreign Key Constraint:** CASCADE delete on member deletion
**Business Rule:** Only one unpaid loan per member allowed

---

## 🎯 Core Features & Operations

### **1. DASHBOARD TAB** 📈

#### Overview Cards
- **Total Members:** Display count of all registered members
- **Active Members:** Show filtered members based on search
- **Total Savings:** Sum of all "Paid" savings records
- **Outstanding Loans:** Calculate total amount due (Principal + Interest)

#### Calculation Formulas
```
Total Outstanding Loans = Σ (Principal + Simple Interest)
                        = Σ (P + (P × R × T) / 100)
                        where P = Principal, R = Rate %, T = Time (months)

Total Savings = Σ (Amount) where Status = "Paid"

Monthly Payment = Total Amount with Interest / Number of Months
                = (Principal + SI) / Time Period
```

#### Member Breakdown
- Real-time member-wise financial summary
- Shows individual savings and loan outstanding
- Search functionality to filter by member name

#### Sharing Features
- **Share on WhatsApp:** Direct share to WhatsApp app with formatted summary
- **Share via Any App:** Generic share intent with chooser
- **Copy to Clipboard:** Copy formatted summary to device clipboard

#### Dashboard Composition
```
┌─────────────────────────────────────────────┐
│         Financial Summary Dashboard         │
├─────────────────────────────────────────────┤
│  [Total Members] [Active Members]           │
│  [Total Savings] [Outstanding Loans]        │
├─────────────────────────────────────────────┤
│  🔍 Search Members: _________________       │
├─────────────────────────────────────────────┤
│  Member Breakdown                           │
│  ┌─────────────────────────────────────┐   │
│  │ Name X                              │   │
│  │ Savings: ₹5000 | Loans: ₹2500      │   │
│  └─────────────────────────────────────┘   │
├─────────────────────────────────────────────┤
│  [📱 Share on WhatsApp] [💬 Share Summary] │
│  [️📎 Copy Summary]                        │
└─────────────────────────────────────────────┘
```

---

### **2. MEMBERS TAB** 👥

#### Features
- **Add Member** (FloatingActionButton)
  - Dialog-based form for new member registration
  - Fields: Name (required), Phone (required), Photo URI (optional)
  - Validation: Non-empty name and phone
  - Confirmation feedback: Toast notification

#### Member Display
- **Elegant Card Layout** with icon and member details
- **Icon Display:** Person icon (40dp) for visual appeal
- **Info Display:** Member name and phone number
- **Real-time Updates:** Auto-refresh when member added

#### Search Functionality
- **Live Search Bar:** Real-time filtering as you type
- **Search Scope:** 
  - Name: Case-insensitive substring match
  - Phone: Exact match on phone digits
- **Empty States:**
  - "No members added yet." - when members list is empty
  - "No members found." - when search returns no results

#### Member Card Details
```
┌────────────────────────────────────┐
│  👤 Name: Priya Sharma             │
│     Phone: 9876543210             │
└────────────────────────────────────┘
```

---

### **3. LOANS TAB** 💳

#### Loan Display
- **Card-based layout** showing all loan transactions
- **Member name** (linked via member ID)
- **Loan details:**
  - Principal amount
  - Interest rate (%)
  - Time period (months)
  - Payment status (Paid / Outstanding)
  
#### Loan Status Indicator
- **Color-coded status:**
  - ✅ Paid: Primary color (Green/Blue)
  - ❌ Outstanding: Error color (Red)

#### Loan Calculations
```
Total Amount with Interest = Principal + Simple Interest
                           = P + (P × R × T) / 100

Example: Principal ₹10,000 @ 12% p.a. for 12 months
         = 10,000 + (10,000 × 12 × 1) / 100
         = 10,000 + 1,200 = ₹11,200
```

---

## 🔧 Business Logic & Validations

### **Member Operations**

#### Add Member
```kotlin
fun addMember(name: String, phone: String, photoUri: String? = null)
```
**Validations:**
- ✓ Name must not be blank
- ✓ Phone must not be blank
**Error Handling:**
- Shows toast: "Member name and phone are required."
- Shows toast: "Could not add member. Please try again."

#### Update Member
- Edit member details
- Error notification on failure

#### Delete Member
- Remove member from system
- **Cascade Effect:** Automatically deletes all associated savings and loans
- Error notification on failure

#### Query Operations
- `getMemberById(id: Long)`: Retrieve specific member
- `getAllMembers()`: Reactive stream of all members (Flow)

---

### **Savings Operations**

#### Add Savings Record
```kotlin
fun addSavings(memberId: Long, amount: Double, date: Long, status: String)
```
**Validations:**
- ✓ Amount > 0
- ✓ Valid member ID
**Status Options:**
- "Paid" - Savings completed
- "Pending" - Awaiting confirmation
**Error Handling:**
- "Amount must be greater than zero"
- "Invalid member ID"
- "Could not add savings entry."

#### Calculations
```kotlin
fun getTotalSavingsByMember(savingsList: List<Savings>): Double
// Sums only "Paid" status savings
```

#### Update/Delete
- Full modification capabilities
- Transaction-level error handling

---

### **Loan Operations**

#### Add Loan
```kotlin
fun addLoan(memberId: Long, principal: Double, interestRate: Double, timePeriod: Int)
```
**Validations:**
- ✓ Valid member ID (> 0)
- ✓ Principal > 0
- ✓ Interest Rate: 0-100%
- ✓ Time Period: 1-360 months (1-30 years)
- ✓ **Business Rule:** Member cannot have another unpaid loan

**Error Messages:**
- "Invalid member ID"
- "Principal amount must be greater than zero"
- "Interest rate cannot be negative"
- "Interest rate cannot exceed 100%"
- "Time period must be at least 1 month"
- "Time period cannot exceed 30 years (360 months)"
- "Member already has unpaid loan."
- "Could not add loan."

#### Interest Calculation
```kotlin
fun calculateTotalWithInterest(loan: Loan): Double {
    val si = (loan.principal * loan.interestRate * loan.timePeriod) / 100
    return loan.principal + si
}
```
**Formula:** Simple Interest = (P × R × T) / 100

#### Monthly Payment Calculation
```kotlin
fun calculateMonthlyPayment(loan: Loan): Double {
    val totalAmount = calculateTotalWithInterest(loan)
    val months = loan.timePeriod
    return if (months > 0) totalAmount / months else 0.0
}
```

#### Mark as Paid
```kotlin
fun markLoanAsPaid(loan: Loan)
```
- Updates loan status to paid
- Enables member to take new loan

#### Outstanding Calculation
```kotlin
val totalOutstandingLoans = Σ (Principal + Interest) 
                            where isPaid = false
```

---

## 🎨 UI Components & Design

### **Technology: Jetpack Compose**

#### Tab Navigation
- **Material3 TabRow** with secondary indicator
- **Three tabs:** Dashboard, Members, Loans
- **Dynamic tab switching** with state management

#### Common Components

| Component | Usage | Details |
|-----------|-------|---------|
| `TabRow` | Navigation | Three tabs with underline indicator |
| `Scaffold` | Layout structure | Container with FAB and tab support |
| `FloatingActionButton` | Add action | Shows only on Members tab |
| `ElevatedCard` | Content container | Used for member and loan cards |
| `OutlinedTextField` | Input fields | For search and member details |
| `AlertDialog` | Modal forms | Add member dialog |
| `LazyColumn` | List rendering | Efficient scrolling lists |
| `Icon` | Visual element | Material icons throughout |
| `Text` | Typography | Various text styles (headline, title, body) |
| `Row/Column` | Layout | Flexible arrangement |
| `Button/TextButton` | Actions | Dialog confirmations and actions |

#### Theme
- **Material3 Design System**
- **Color Scheme:** Dynamic (Light/Dark mode support)
- **Typography:** Material3 standard font styles
- **Dark Mode:** `isSystemInDarkTheme()` detection with surface layer adjustment

#### Dialog Components

**Add Member Dialog:**
```
┌─────────────────────────────┐
│    Add Member               │
├─────────────────────────────┤
│  Name: [_________________]  │
│  Phone: [_________________] │
│  Photo URI: [_____________] │
├─────────────────────────────┤
│  [Add]          [Cancel]    │
└─────────────────────────────┘
```

---

## 💾 Database Layer (Room & SQLite)

### **Database Configuration**
- **Database Name:** `micro_finance_database`
- **Version:** 1
- **Entities:** Member, Savings, Loan
- **Export Schema:** Disabled

### **DAOs (Data Access Objects)**

#### MemberDao
```kotlin
@Insert suspend insert(member: Member): Long
@Update suspend update(member: Member)
@Delete suspend delete(member: Member)
@Query getAllMembers(): Flow<List<Member>>
@Query getMemberById(id: Long): Member?
```

#### SavingsDao
```kotlin
@Insert suspend insert(savings: Savings): Long
@Update suspend update(savings: Savings)
@Delete suspend delete(savings: Savings)
@Query getAllSavings(): Flow<List<Savings>>
@Query getSavingsByMember(memberId: Long): Flow<List<Savings>>
```

#### LoanDao
```kotlin
@Insert suspend insert(loan: Loan): Long
@Update suspend update(loan: Loan)
@Delete suspend delete(loan: Loan)
@Query getAllLoans(): Flow<List<Loan>>
@Query getLoansByMember(memberId: Long): Flow<List<Loan>>
@Query getUnpaidLoanCount(memberId: Long): Int
```

### **Data Flow with Kotlin Flow**
- Reactive streams for real-time UI updates
- `Flow` converted to `StateFlow` in ViewModels
- Sharing strategy: `Lazily` for optimized resource usage
- Automatic recomposition on data changes

---

## 📱 ViewModel Layer (Business Logic)

### **MemberViewModel**
**Responsibilities:**
- Member CRUD operations
- Stream all members as StateFlow
- UI error messaging via SharedFlow
- Input validation for member data

**StateFlows:**
- `allMembers: StateFlow<List<Member>>` - All registered members

**Key Functions:**
- `addMember(name, phone, photoUri)` - Register new member
- `updateMember(member)` - Modify member details
- `deleteMember(member)` - Remove member
- `getMemberById(id)` - Fetch specific member

---

### **SavingsViewModel**
**Responsibilities:**
- Savings transaction management
- Aggregate calculations
- Input validation with ValidationResult

**StateFlows:**
- `allSavings: StateFlow<List<Savings>>` - All savings records
- `totalSavings: StateFlow<Double>` - Sum of paid savings

**Key Functions:**
- `addSavings(memberId, amount, date, status)` - Record savings
- `updateSavings(savings)` - Modify recording
- `deleteSavings(savings)` - Remove record
- `getSavingsByMember(memberId)` - Member-specific savings
- `getTotalSavingsByMember(list)` - Calculate member total
- `validateSavings(amount, memberId)` - Input validation

**Validation Rules:**
- Amount > 0
- Valid member ID

---

### **LoanViewModel**
**Responsibilities:**
- Complete loan lifecycle management
- Complex calculations (interest, monthly payment)
- Comprehensive validation
- Business constraints enforcement

**StateFlows:**
- `allLoans: StateFlow<List<Loan>>` - All loans
- `totalOutstandingLoans: StateFlow<Double>` - Outstanding amount
- `totalLoanValue: StateFlow<Double>` - Principal sum

**Key Functions:**
- `addLoan(memberId, principal, interestRate, timePeriod)` - Create loan
- `updateLoan(loan)` - Modify loan details
- `deleteLoan(loan)` - Remove loan
- `markLoanAsPaid(loan)` - Mark as paid
- `getLoansByMember(memberId)` - Member loans
- `calculateTotalWithInterest(loan)` - Interest calculation
- `calculateMonthlyPayment(loan)` - EMI calculation
- `getTotalOutstandingByMember(loans)` - Member outstanding
- `validateLoan(...)` - Comprehensive validation

**Validation Rules:**
- Principal > 0
- Interest Rate: 0-100%
- Time Period: 1-360 months
- No duplicate unpaid loans per member

---

## 🔄 Coroutines & Async Operations

### **ViewModelScope**
- Tied to ViewModel lifecycle
- Automatically cancelled on ViewModel destruction
- Used for database operations and UI events

### **Kotlin Flow & StateFlow**
- **Flow:** Async data stream for database queries
- **StateFlow:** Hot flow with current state, used in UI
- **SharingStarted.Lazily:** Automatic subscription management

### **Error Handling**
```kotlin
runCatching {
    // Database operation
}.onFailure {
    // Emit user-friendly error message
}
```

---

## 📊 Data Flow Examples

### **Adding a Member - Complete Flow**

```
1. User clicks FAB on Members Tab
        ↓
2. AddMemberDialog appears
        ↓
3. User enters Name, Phone, optional Photo URI
        ↓
4. User clicks "Add" button
        ↓
5. Dialog validation checks
   (name != blank && phone != blank)
        ↓
6. Calls: memberViewModel.addMember(name, phone, photoUri)
        ↓
7. ViewModel launches coroutine in viewModelScope
        ↓
8. Calls: memberRepository.insert(Member(...))
        ↓
9. Repository calls: memberDao.insert(member)
        ↓
10. Room ORM persists to SQLite database
        ↓
11. MemberViewModel.allMembers Flow emits updated list
        ↓
12. MembersTab receives new StateFlow value
        ↓
13. Compose recomposes and displays updated member list
        ↓
14. Toast displayed: "Member added successfully"
        ↓
15. Dialog dismisses
```

### **Dashboard Real-time Update - Complete Flow**

```
1. App displays Dashboard
        ↓
2. Flows subscribed to: allMembers, totalSavings, totalOutstandingLoans
        ↓
3. User adds member on Members Tab
        ↓
4. Database updated
        ↓
5. MemberViewModel.allMembers emits new list
        ↓
6. Dashboard receives update via collectAsState()
        ↓
7. Member count card recomposes with new value
        ↓
8. Similarly for totals if savings/loans added
```

---

## 🧪 Testing Infrastructure

### **Test Files Included**
- **Unit Tests:** ViewModel and Repository logic testing
- **Integration Tests:** DAO and database operations
- **Mock Objects:** Mockito framework for dependencies

### **Test Coverage Areas**
- CRUD operations for all entities
- Calculation functions (interest, payment)
- Validation logic
- Flow transformations

---

## 🚀 Build & Deployment

### **Build Configuration**
- **Target SDK:** 36 (Android 15)
- **Min SDK:** 24 (Android 7.0 - Nougat)
- **Java Version:** 11
- **Kotlin JVM Target:** 11
- **Gradle Wrapper:** Version 8.10+

### **Key Dependencies**
- Jetpack Compose BOM (Latest)
- Android Core KTX
- Lifecycle (ViewModel, LiveData)
- Room (Database)
- Coroutines (Android)
- Material Components

### **Build Process**
```bash
./gradlew assembleDebug   # Debug APK
./gradlew assembleRelease # Release APK
```

---

## 🔐 Data Security & Integrity

### **Database Constraints**
- Foreign Key constraints with CASCADE deletion
- Unique primary keys for each entity
- Indexed columns for fast queries

### **Data Validation**
- Input validation at ViewModel layer
- Business rule enforcement (no duplicate unpaid loans)
- Type safety with Kotlin

### **Backup & Recovery**
- Android backup agent configured
- Data extraction rules defined
- SQLite database handles transaction consistency

---

## 💡 Recent Enhancements

### **Members Tab Improvements (Latest Update)**
1. **Add Member Feature**
   - FAB (Floating Action Button) for quick access
   - Dialog with responsive form
   - Optional photo URI support

2. **Enhanced Design**
   - Elevated cards with modern appearance
   - Person icon (Material Icons) for visual identification
   - Improved spacing and typography

3. **Search Functionality**
   - Real-time search bar
   - Name and phone filtering
   - Case-insensitive search
   - "No members found" state handling

4. **Better UX**
   - Empty state messages
   - Toast notifications for feedback
   - Responsive layout using Compose

---

## 📈 Scalability & Future Enhancements

### **Potential Future Features**
1. **Image Picker:** For member photo selection
2. **Export Reports:** PDF/Excel financial summaries
3. **Biometric Auth:** Fingerprint/Face ID security
4. **Multi-user Support:** Role-based access control
5. **Cloud Sync:** Backup to cloud storage
6. **SMS Reminders:** Payment due date notifications
7. **Advanced Analytics:** Charts and graphs
8. **Multi-language:** Localization support
9. **Offline Mode:** Full offline-first capability
10. **Transaction History:** Detailed audit logs

---

## 📞 Support & Documentation

### **Project Structure**
```
MahilaShaktiUnnati/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/mahilashaktiunnati/
│   │   │   │   ├── MainActivity.kt (UI Root)
│   │   │   │   ├── data/
│   │   │   │   │   ├── Member.kt
│   │   │   │   │   ├── Savings.kt
│   │   │   │   │   ├── Loan.kt
│   │   │   │   │   ├── MemberDao.kt
│   │   │   │   │   ├── SavingsDao.kt
│   │   │   │   │   ├── LoanDao.kt
│   │   │   │   │   ├── MemberRepository.kt
│   │   │   │   │   ├── SavingsRepository.kt
│   │   │   │   │   ├── LoanRepository.kt
│   │   │   │   │   ├── MicroFinanceDatabase.kt
│   │   │   │   │   ├── viewmodel/
│   │   │   │   │   │   ├── MemberViewModel.kt
│   │   │   │   │   │   ├── SavingsViewModel.kt
│   │   │   │   │   │   ├── LoanViewModel.kt
│   │   │   │   │   │   └── MicroFinanceViewModelFactory.kt
│   │   │   │   ├── ui/theme/
│   │   │   │   │   ├── Theme.kt
│   │   │   │   │   └── Type.kt
│   │   │   ├── AndroidManifest.xml
│   │   ├── test/ (Unit Tests)
│   │   └── androidTest/ (Integration Tests)
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/libs.versions.toml (Dependency versions)
├── build.gradle.kts (Root config)
└── settings.gradle.kts
```

---

## 📋 Quick Reference - Feature Checklist

**Core Features:**
- ✅ Member Management (Add, Update, Delete, View)
- ✅ Savings Tracking (Record, Calculate, Aggregate)
- ✅ Loan Management (Create, Calculate Interest, Mark Paid)
- ✅ Financial Dashboard (Summary, Statistics, Sharing)
- ✅ Real-time Search (Members by name/phone)
- ✅ Data Persistence (Room Database with SQLite)
- ✅ Input Validation (Comprehensive checks)
- ✅ Material Design (Material3 UI)
- ✅ Dark Mode (System theme support)
- ✅ Error Handling (User-friendly messages)

**UI/UX Features:**
- ✅ Tab-based Navigation
- ✅ Floating Action Button
- ✅ Responsive Cards
- ✅ Modern Icons
- ✅ Toast Notifications
- ✅ Search Bar
- ✅ Empty States
- ✅ Dialog Forms
- ✅ Status Indicators

**Technical Features:**
- ✅ MVVM Architecture
- ✅ Repository Pattern
- ✅ Coroutines & Flow
- ✅ Dependency Injection
- ✅ Room ORM
- ✅ Reactive UI (Compose)
- ✅ Unit Tests
- ✅ Integration Tests
- ✅ Foreign Key Constraints
- ✅ Cascade Deletion

---

**Version:** 1.0  
**Last Updated:** May 6, 2026  
**Status:** Active Development  


