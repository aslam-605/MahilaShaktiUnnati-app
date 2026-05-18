# Mahila Shakti Unnati - Architecture & Data Flow Diagrams

## 🏗️ System Architecture Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                     ANDROID APPLICATION                         │
│                   (Mahila Shakti Unnati)                        │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│                         UI LAYER                                 │
│                    (Jetpack Compose)                            │
├──────────┬────────────────┬────────────────┬───────────────────┤
│ Dashboard│   Members Tab  │    Loans Tab   │    Components     │
│   Tab    │                │                │    (Dialogs,      │
│          │  • Add Member  │                │     Cards,        │
│ • Cards  │  • Search Bar  │  • Loan List   │     Icons)        │
│ • Summary│  • Member List │  • Loan Status │                   │
│ • Search │  • FAB Button  │  • Calculations│                   │
│ • Share  │                │                │                   │
└──────────┴────────────────┴────────────────┴───────────────────┘
           ↕                  ↕                  ↕
┌─────────────────────────────────────────────────────────────────┐
│                    VIEWMODEL LAYER                              │
│              (Business Logic & State Management)                │
├──────────────────┬──────────────────┬──────────────────────────┤
│ MemberViewModel  │SavingsViewModel  │  LoanViewModel           │
│                  │                  │                          │
│ • addMember()    │ • addSavings()   │ • addLoan()              │
│ • updateMember() │ • updateSavings()│ • markLoanAsPaid()       │
│ • deleteMember() │ • deleteSavings()│ • calculateInterest()    │
│ • allMembers     │ • totalSavings   │ • calculateEMI()         │
│   (StateFlow)    │   (StateFlow)    │ • totalOutstanding()     │
│ • getMemberById()│ • getSavingsBy   │ • totalLoanValue         │
│                  │   Member()       │ • validateLoan()         │
│ • validateInput()│ • validateInput()│                          │
└──────────────────┴──────────────────┴──────────────────────────┘
           ↕                  ↕                  ↕
┌─────────────────────────────────────────────────────────────────┐
│                   REPOSITORY LAYER                              │
│            (Data Access Abstraction Pattern)                    │
├──────────────────┬──────────────────┬──────────────────────────┤
│ MemberRepository │SavingsRepository │  LoanRepository          │
│                  │                  │                          │
│ • insert()       │ • insert()       │ • insert()               │
│ • update()       │ • update()       │ • update()               │
│ • delete()       │ • delete()       │ • delete()               │
│ • getAllMembers()│ • getAllSavings()│ • getAllLoans()          │
│ • getMemberById()│ • getSavingsByMem│ • getLoansByMember()     │
│                  │   ber()          │ • hasUnpaidLoans()       │
└──────────────────┴──────────────────┴──────────────────────────┘
           ↕                  ↕                  ↕
┌─────────────────────────────────────────────────────────────────┐
│                      DAO LAYER                                  │
│          (Database Access Objects - Room Framework)            │
├──────────────────┬──────────────────┬──────────────────────────┤
│   MemberDao      │   SavingsDao     │     LoanDao              │
│                  │                  │                          │
│ • @Insert        │ • @Insert        │ • @Insert                │
│ • @Update        │ • @Update        │ • @Update                │
│ • @Delete        │ • @Delete        │ • @Delete                │
│ • @Query         │ • @Query         │ • @Query                 │
│   getAllMembers()│   getAllSavings()│   getAllLoans()          │
│   getMemberById()│  getSavingsByMem │  getLoansByMember()      │
│                  │   ber()          │  getUnpaidLoanCount()    │
└──────────────────┴──────────────────┴──────────────────────────┘
           ↕                  ↕                  ↕
┌─────────────────────────────────────────────────────────────────┐
│                    ROOM DATABASE (SQLite)                       │
│              (Local Data Persistence Layer)                     │
├──────────────────┬──────────────────┬──────────────────────────┤
│   members        │     savings      │      loans               │
│   TABLE          │     TABLE        │      TABLE               │
│                  │                  │                          │
│ • id (PK)        │ • id (PK)        │ • id (PK)                │
│ • name           │ • memberId (FK)  │ • memberId (FK)          │
│ • phone          │ • amount         │ • principal              │
│ • photoUri       │ • date           │ • interestRate           │
│                  │ • status         │ • timePeriod             │
│ Indexes:         │                  │ • isPaid                 │
│ • PRIMARY KEY    │ Indexes:         │                          │
│ • memberId       │ • PRIMARY KEY    │ Indexes:                 │
│ (in FK)          │ • memberId       │ • PRIMARY KEY            │
│                  │ (in FK)          │ • memberId (in FK)       │
└──────────────────┴──────────────────┴──────────────────────────┘

Legend:
PK = Primary Key | FK = Foreign Key | ↕ = Data Flow
```

---

## 🔄 Complete Data Flow Diagrams

### **Flow 1: Add Member Operation**

```
┌─────────────────────────────────────────────────────────────┐
│ USER INTERFACE - Compose UI                                 │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ 1. User on Members Tab                                 │  │
│ │    Sees: [Members List] [FAB Button]                   │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Click FAB
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 2. AddMemberDialog Composable Shows                         │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ Title: "Add Member"                                   │  │
│ │ Fields:                                               │  │
│ │  [Name TextBox] ← User types "Priya"                 │  │
│ │  [Phone TextBox] ← User types "9876543210"           │  │
│ │  [Photo URI TextBox] ← (optional)                    │  │
│ │ [Add Button]  [Cancel Button]                         │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Click Add
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 3. Dialog Validation (Compose Layer)                        │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ if (name.isNotBlank() && phone.isNotBlank())           │  │
│ │   → Validation PASSED ✓                                │  │
│ │ else                                                   │  │
│ │   → Show error, return                                 │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Validation passed
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 4. Call ViewModel                                           │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ memberViewModel.addMember(                             │  │
│ │   name="Priya",                                        │  │
│ │   phone="9876543210",                                  │  │
│ │   photoUri=null                                        │  │
│ │ )                                                      │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Launch Coroutine
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 5. MemberViewModel Processing                               │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ viewModelScope.launch {                                │  │
│ │   if (name.isBlank() || phone.isBlank())               │  │
│ │     → emit error message & return                      │  │
│ │                                                         │  │
│ │   val member = Member(                                 │  │
│ │     id = 0 (auto-gen),                                 │  │
│ │     name = "Priya",                                    │  │
│ │     phone = "9876543210",                              │  │
│ │     photoUri = null                                    │  │
│ │   )                                                    │  │
│ │   memberRepository.insert(member)                      │  │
│ │ }                                                      │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Async operation
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 6. Repository Layer                                         │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ class MemberRepository {                               │  │
│ │   suspend fun insert(member: Member) =                 │  │
│ │     memberDao.insert(member)                           │  │
│ │ }                                                      │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Delegate to DAO
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 7. DAO Layer (Room)                                         │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ @Dao                                                   │  │
│ │ interface MemberDao {                                  │  │
│ │   @Insert                                              │  │
│ │   suspend fun insert(member: Member): Long             │  │
│ │ }                                                      │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ ORM Mapping
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 8. SQLite Database                                          │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ INSERT INTO members (name, phone, photoUri)            │  │
│ │ VALUES ('Priya', '9876543210', NULL)                   │  │
│ │                                                         │  │
│ │ Result: New member assigned id=1                       │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Success
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 9. Flow Emission (Back to ViewModel)                        │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ memberDao.getAllMembers() emits updated list:          │  │
│ │ [Member(id=1, name="Priya", phone="9876543210", ...)] │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ Flow propagation
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 10. ViewModel StateFlow Update                              │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ allMembers: StateFlow<List<Member>> =                  │  │
│ │ [Member(id=1, name="Priya", ...)]                      │  │
│ │                                                         │  │
│ │ Collectors notified of new state                       │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ State collected
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 11. Compose Recomposition                                   │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ MembersTab recomposes:                                 │  │
│ │ val members by memberViewModel.allMembers.collectAsState()
│ │                                                         │  │
│ │ LazyColumn now renders:                                │  │
│ │ ┌──────────────────────────────────────┐               │  │
│ │ │ ElevatedCard {                        │               │  │
│ │ │   Row {                               │               │  │
│ │ │     Icon(Icons.Default.Person)        │               │  │
│ │ │     Column {                          │               │  │
│ │ │       Text("Priya")                   │               │  │
│ │ │       Text("9876543210")              │               │  │
│ │ │     }                                 │               │  │
│ │ │   }                                   │               │  │
│ │ │ }                                     │               │  │
│ │ └──────────────────────────────────────┘               │  │
│ └────────────────────────────────────────────────────────┘  │
└──────────────────┬─────────────────────────────────────────┘
                   │ UI Updated
                   ↓
┌─────────────────────────────────────────────────────────────┐
│ 12. User Sees Result                                        │
│ ┌────────────────────────────────────────────────────────┐  │
│ │ Screen Updates to show:                                │  │
│ │ [Members List]                                         │  │
│ │ ┌──────────────────────────────────────┐               │  │
│ │ │ 👤 Priya - 9876543210               │ ← NEW!       │  │
│ │ └──────────────────────────────────────┘               │  │
│ │                                                         │  │
│ │ Toast: "Member added!"                                 │  │
│ │ Dialog: Closed                                         │  │
│ └────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

---

### **Flow 2: Dashboard Real-time Update**

```
Background: Multiple StateFlows active

DataSources:
├─ memberViewModel.allMembers
├─ savingsViewModel.totalSavings
└─ loanViewModel.totalOutstandingLoans


Timeline: Member Added → Dashboard Updates

t=0: Dashboard rendered
┌─────────────────────────────────┐
│  Total Members: 0               │
│  Total Savings: ₹0              │
│  Outstanding Loans: ₹0          │
└─────────────────────────────────┘


t=1: User adds member on Members Tab
Member 1: Priya
├─ Savings: ₹1,000 (Paid)
└─ Loans: ₹10,000 (Unpaid)


t=2: Flows emit updated data
allMembers: [Priya]
totalSavings: ₹1,000
totalOutstandingLoans: ₹11,200
  └─ (₹10,000 + interest)


t=3: Dashboard Composables collect new states
┌──────────────────────────────────────┐
│  Total Members: 1  ← UPDATED         │
│  Active Members: 1 ← UPDATED         │
│  Total Savings: ₹1,000 ← UPDATED     │
│  Outstanding: ₹11,200 ← UPDATED      │
├──────────────────────────────────────┤
│  Member Breakdown:                   │
│  └─ Priya                            │
│     Savings: ₹1,000                  │
│     Loans: ₹11,200                   │
└──────────────────────────────────────┘


t=4: User can share updated summary
"Financial Summary - Mahila Shakti Unnati
Total Savings: ₹1,000
Total Outstanding Loans: ₹11,200
Member Breakdown:
- Priya: Savings ₹1,000, Loans ₹11,200"
```

---

### **Flow 3: Add Loan with Validation**

```
User Action → Add Loan for Member

1. User on Loans Tab
2. Clicks "Add Loan"
3. Dialog appears
4. Enters:
   - Member: Priya (ID=1)
   - Principal: ₹10,000
   - Rate: 12%
   - Duration: 12 months

5. Clicks "Add"

                    ↓ VALIDATION LAYER
                    
   Check 1: Principal > 0
   ✓ 10,000 > 0 → PASS
   
   Check 2: Interest 0-100%
   ✓ 12% within range → PASS
   
   Check 3: Duration 1-360 months
   ✓ 12 within range → PASS
   
   Check 4: Member exists & valid
   ✓ Member ID 1 exists → PASS
   
   Check 5: CRITICAL - No unpaid loans
   
   SELECT UNPAID loans for member 1:
   Query: SELECT COUNT(*) FROM loans
          WHERE memberId=1 AND isPaid=false
   
   Case A: Result = 0
   ✓ NO unpaid loans → PASS
   → Proceed to insert
   
   Case B: Result > 0
   ✗ UNPAID LOAN EXISTS → FAIL
   → Toast: "Member already has unpaid loan"
   → Return without inserting

6A. SUCCESS Path:
   - Create Loan object
   - Insert into database
   - Calculate: 10,000 + (10,000×12×1)/100 = 11,200
   - Emit to allLoans Flow
   - Dashboard updates:
     Outstanding Loans: ₹11,200
   - Toast: "Loan added!"

6B. FAILURE Path:
   - Show error toast
   - Dialog remains open
   - User can modify or cancel
```

---

### **Flow 4: Search Members Real-time**

```
User starts typing in Search Bar

t=0: No text typed
filteredMembers = allMembers (all 5 members shown)

User types: "P"
t=1: 
Search Query = "P"
filteredMembers = members where 
  name.contains("P", ignoreCase=true) 
  OR phone.contains("P")
Results: ["Priya", "Poonam", "Pallavi"]

User types: "Pr"
t=2:
Search Query = "Pr"
filteredMembers = ["Priya", "Prem"]

User types: "Pry"
t=3:
Search Query = "Pry"
filteredMembers = ["Priya"]
└─ Shows single card: Priya | 9876543210

User continues: "Pryz" (typo)
t=4:
Search Query = "Pryz"
filteredMembers = []
Display: "No members found."

User backspaces: "Pry"
t=5:
Search Query = "Pry"  
filteredMembers = ["Priya"]
└─ Back to showing Priya

User clears completely
t=6:
Search Query = ""
filteredMembers = allMembers (all members shown again)


Real-time Flow:
┌────────────────────────────────┐
│ SearchQuery State Changes      │
└────────────────────────────────┘
           ↓ (each character)
┌────────────────────────────────┐
│ Filter Logic Runs              │
│ (case-insensitive match)       │
└────────────────────────────────┘
           ↓
┌────────────────────────────────┐
│ filteredMembers Updated        │
│ (calculated property)          │
└────────────────────────────────┘
           ↓
┌────────────────────────────────┐
│ Compose Recomposes LazyColumn  │
│ Items updated instantly        │
└────────────────────────────────┘
```

---

### **Flow 5: Loan Payment & Outstanding Update**

```
SCENARIO: Member repays loan

Before:
┌─────────────────────────────┐
│ Loan ID: 1                  │
│ Member: Priya               │
│ Principal: ₹10,000          │
│ Interest Rate: 12% p.a.     │
│ Duration: 12 months         │
│ Status: Outstanding         │
│ Total Amount: ₹11,200       │
├─────────────────────────────┤
│ Dashboard Shows:            │
│ Outstanding Total: ₹11,200  │
└─────────────────────────────┘


PAYMENT RECEIVED → Mark as Paid

ViewModel Action:
loanViewModel.markLoanAsPaid(loan)
  └─ Launches coroutine
     └─ paidLoan = loan.copy(isPaid = true)
        └─ loanRepository.update(paidLoan)
           └─ loanDao.update(loan)
              └─ UPDATE loans 
                 SET isPaid = true 
                 WHERE id = 1


Database After Update:
┌─────────────────────────────┐
│ Loan ID: 1                  │
│ Member: Priya               │
│ isPaid: true ✓ (changed)    │
└─────────────────────────────┘


Calculations Trigger:

loanViewModel.totalOutstandingLoans
├─ Recalculates:
│  Filter: loans where isPaid = false
│  Sum unpaid: (Principal + Interest) for each
│  
├─ Removed from calculation:
│  └─ This loan (isPaid = true now)
│  
└─ New outstanding total: ₹0 (if this was only loan)


Dashboard Updates:

Before:                     After:
Outstanding: ₹11,200  →    Outstanding: ₹0


UI Changes:
┌──────────────────────┐     ┌──────────────────────┐
│ Outstanding Loans    │     │ Outstanding Loans    │
│ ₹11,200 (ERROR RED)  │  →  │ ₹0 (PRIMARY GREEN)   │
└──────────────────────┘     └──────────────────────┘


Loan Status in Loans Tab:

Before:                    After:
┌──────────────────────┐   ┌──────────────────────┐
│ Priya's Loan         │   │ Priya's Loan         │
│ Principal: ₹10,000   │   │ Principal: ₹10,000   │
│ Status: Outstanding  │ → │ Status: Paid ✓       │
│ (RED)                │   │ (GREEN)              │
└──────────────────────┘   └──────────────────────┘


Result:
- Member can now take new loan
- Dashboard summary improved
- Can share updated report
```

---

## 📊 Database Schema Diagram

```
┌──────────────────────────────────────────────────────────────┐
│ MEMBERS TABLE (Parent Entity)                                │
├──────────────────────────────────────────────────────────────┤
│ ┌─────────────────────────────────────────────────────────┐ │
│ │ Column      │ Type    │ Constraint │ Description        │ │
│ ├─────────────┼─────────┼────────────┼────────────────────┤ │
│ │ id          │ INTEGER │ PK, AI     │ Unique identifier  │ │
│ │ name        │ TEXT    │ NOT NULL   │ Member name        │ │
│ │ phone       │ TEXT    │ NOT NULL   │ Phone number       │ │
│ │ photoUri    │ TEXT    │ NULL       │ Photo URL/Path     │ │
│ └─────────────────────────────────────────────────────────┘ │
└──────────────────────────────┬───────────────────────────────┘
                               │
                ONE-TO-MANY    │
         ┌──────────────────────┴──────────────────────┐
         ↓                                              ↓

┌──────────────────────────────────┐  ┌──────────────────────────────────┐
│ SAVINGS TABLE (Child)            │  │ LOANS TABLE (Child)              │
├──────────────────────────────────┤  ├──────────────────────────────────┤
│ ┌───────────────────────────────┐│  │ ┌───────────────────────────────┐│
│ │ id        │ INTEGER │ PK, AI   ││  │ │ id          │ INTEGER │ PK   ││
│ │ memberId  │ INTEGER │ FK       ││  │ │ memberId    │ INTEGER │ FK   ││
│ │ amount    │ REAL    │ NOT NULL ││  │ │ principal   │ REAL    │ NN   ││
│ │ date      │ INTEGER │ NOT NULL ││  │ │ interestRate│ REAL    │ NN   ││
│ │ status    │ TEXT    │ NOT NULL ││  │ │ timePeriod  │ INTEGER │ NN   ││
│ │           │         │ (INDEX)  ││  │ │ isPaid      │ INTEGER │ NN   ││
│ │           │         │          ││  │ │             │         │(INDEX)││
│ └───────────────────────────────┘│  │ └───────────────────────────────┘│
└──────────────────────────────────┘  └──────────────────────────────────┘

Foreign Key Constraints:
━━━━━━━━━━━━━━━━━━━━━━━━
savings.memberId → members.id (ON DELETE CASCADE)
loans.memberId   → members.id (ON DELETE CASCADE)

Index Strategy:
━━━━━━━━━━━━━━━
- All PKs indexed automatically
- memberId indexed for FK lookups
- Enables fast filtering by member
```

---

## 🔀 State Management Flow Diagram

```
┌─────────────────────────────────────────────────────┐
│ Compose UI State (remember { mutableStateOf })      │
├─────────────────────────────────────────────────────┤
│ • selectedTab: Int                                  │
│ • showAddDialog: Boolean                            │
│ • searchQuery: String (per tab)                     │
│ • name, phone, photoUri (in dialog)                 │
│ → Local, ephemeral, resets on recomposition        │
└──────────────┬──────────────────────────────────────┘
               │
               │ collectAsState()
               ↓
┌─────────────────────────────────────────────────────┐
│ ViewModel StateFlow (persistent)                    │
├─────────────────────────────────────────────────────┤
│ MemberViewModel:                                    │
│  • allMembers: StateFlow<List<Member>>              │
│  • uiMessages: SharedFlow<String>                   │
│                                                     │
│ SavingsViewModel:                                   │
│  • allSavings: StateFlow<List<Savings>>             │
│  • totalSavings: StateFlow<Double>                  │
│  • uiMessages: SharedFlow<String>                   │
│                                                     │
│ LoanViewModel:                                      │
│  • allLoans: StateFlow<List<Loan>>                  │
│  • totalOutstandingLoans: StateFlow<Double>         │
│  • totalLoanValue: StateFlow<Double>                │
│  • uiMessages: SharedFlow<String>                   │
│ → Survives configuration changes                    │
│ → Tied to ViewModel lifecycle                       │
└──────────────┬──────────────────────────────────────┘
               │
               │ repository methods
               ↓
┌─────────────────────────────────────────────────────┐
│ Repository Layer (data operations)                  │
├─────────────────────────────────────────────────────┤
│ • insert, update, delete (suspend)                  │
│ • query methods (return Flow)                       │
│ → Abstracts DAO calls                               │
│ → Handles business logic                            │
└──────────────┬──────────────────────────────────────┘
               │
               │ DAO operations
               ↓
┌─────────────────────────────────────────────────────┐
│ Room DAO Layer (@Dao, @Entity)                      │
├─────────────────────────────────────────────────────┤
│ • @Insert (suspend)                                 │
│ • @Update (suspend)                                 │
│ • @Delete (suspend)                                 │
│ • @Query rooms emitting Flow                        │
│ → Maps Kotlin to SQL                                │
│ → Generates implementation                          │
└──────────────┬──────────────────────────────────────┘
               │
               │ SQL database calls
               ↓
┌─────────────────────────────────────────────────────┐
│ SQLite Database (micro_finance_database)            │
├─────────────────────────────────────────────────────┤
│ • Persistent storage                                │
│ • Transaction support                               │
│ • Foreign key enforcement                           │
│ • Index optimization                                │
└─────────────────────────────────────────────────────┘
```

---

## ⏱️ Lifecycle Diagram

```
APPLICATION LIFECYCLE
═══════════════════════

onCreate (MainActivity)
├─ Initialize database
│  └─ Room.databaseBuilder()
│     └─ Creates connection pool
├─ Create repositories
│  ├─ MemberRepository(memberDao)
│  ├─ SavingsRepository(savingsDao)
│  └─ LoanRepository(loanDao)
├─ Create ViewModels with factory
│  ├─ MemberViewModel(memberRepository)
│  ├─ SavingsViewModel(savingsRepository)
│  └─ LoanViewModel(loanRepository)
└─ Setup Compose content
   └─ Theme + AppRoot()

setContent (Jetpack Compose)
├─ Theme applied
└─ Composable tree rendered

AppRoot() Composition
├─ Initialize mutable states
│  ├─ selectedTab
│  └─ showAddDialog
├─ Setup UI message collectors
│  └─ LaunchedEffect → collect flows
├─ Render Scaffold
│  ├─ TabRow (navigation)
│  ├─ Current tab content
│  └─ FAB (conditional)
└─ Render Dialog (conditional)


TAB CONTENT LIFECYCLE
═════════════════════

Dashboard Tab:
  ├─ collectAsState()
  │  ├─ memberViewModel.allMembers
  │  ├─ savingsViewModel.totalSavings
  │  └─ loanViewModel.totalOutstandingLoans
  ├─ Calculate member summaries
  ├─ Apply search filter
  └─ Render cards

Members Tab:
  ├─ collectAsState()
  │  └─ memberViewModel.allMembers
  ├─ Maintain search state
  ├─ Calculate filtered list
  └─ Render member cards

Loans Tab:
  ├─ collectAsState()
  │  └─ loanViewModel.allLoans
  ├─ Join with member names
  └─ Render loan cards


DIALOG LIFECYCLE
════════════════

AddMemberDialog appears:
├─ Show AlertDialog composable
├─ Initialize local state
│  ├─ name
│  ├─ phone
│  └─ photoUri
└─ User interaction

User action:
├─ Fills form
├─ Clicks Add
├─ Validation runs
│  └─ if valid:
│     └─ Dismiss dialog
│     └─ Call ViewModel
└─ Dialog recomposes/dismisses


DATABASE OPERATION TIMELINE
═════════════════════════════

Insert Operation:
  1. viewModelScope.launch → Coroutine
  2. memberRepository.insert(member)
  3. memberDao.insert(member) → Suspend
  4. Room generates SQL → INSERT statement
  5. SQLite executes INSERT
  6. Returns row ID
  7. memberDao.getAllMembers() emits updated Flow
  8. ViewModel receives new data
  9. StateFlow updates
  10. Composed RECOMPOSES

Query Operation:
  1. memberDao.getAllMembers() → Flow<List<Member>>
  2. Room generates SQL → SELECT statement
  3. SQLite executes query
  4. Maps result to List<Member>
  5. Emits on Flow
  6. ViewModel.stateIn() converts to StateFlow
  7. Compose collectors receive value
  8. Component recomposes with new data
```

---

## 🎭 State Transitions Diagram

```
APP STATES
══════════════════════════════════════════════════════════════╗

Initial State:
  ├─ members: []
  ├─ savings: []
  ├─ loans: []
  ├─ totalSavings: 0
  ├─ totalOutstanding: 0
  └─ selectedTab: Dashboard


Add Member Action:
  │ 
  └─→ database.insert(member)
      │
      ├─→ members: [member1]
      ├─→ member count: 1
      ├─→ Dashboard updates
      └─→ Search enabled


Search Action:
  │
  └─→ searchQuery: "Pry"
      │
      └─→ filteredMembers: [member_matching_query]
          │
          └─→ Cards filtered in UI


Add Savings Action:
  │
  └─→ database.insert(savings)
      │
      ├─→ savings: [savings1]
      ├─→ totalSavings calculation triggered
      ├─→ totalSavings: ₹1000
      └─→ Dashboard card updates


Add Loan Action:
  │
  ├─→ Validation check: member.hasUnpaidLoans?
  │
  ├─→ NO (proceed):
  │   └─→ database.insert(loan)
  │       │
  │       ├─→ loans: [loan1]
  │       ├─→ totalOutstanding calculation
  │       ├─→ totalOutstanding: ₹11,200
  │       └─→ Dashboard updates
  │
  └─→ YES (block):
      └─→ Show error toast
          │
          └─→ State unchanged


Mark Loan as Paid:
  │
  └─→ database.update(loan.copy(isPaid=true))
      │
      ├─→ totalOutstanding recalculates
      ├─→ Removes paid loan from calculation
      ├─→ totalOutstanding: ₹0 (if only loan)
      ├─→ Member can now take new loan
      └─→ Dashboard updates


Share Action:
  │
  ├─→ Build formatted summary
  ├─→ Include dashboard totals & members
  └─→ Send via:
      ├─ WhatsApp
      ├─ Any App (chooser)
      └─ Copy (clipboard)


Delete Member Action:
  │
  └─→ database.delete(member)
      │
      ├─→ CASCADE: delete all member's savings
      ├─→ CASCADE: delete all member's loans
      ├─→ members: [remaining members]
      ├─→ totals recalculate
      └─→ Dashboard updates


Screen Rotation / Configuration Change:
  │
  ├─→ Compose UI state resets
  │   └─ searchQuery cleared
  │   └─ dialog closed
  │
  ├─→ ViewModel persists (not destroyed)
  │   ├─ allMembers StateFlow continues
  │   ├─ totalSavings StateFlow continues
  │   └─ totalOutstanding StateFlow continues
  │
  └─→ UI recomposes with persisted data
      └─ No data loss


App Killed & Restarted:
  │
  ├─→ Database survives (local storage)
  │   └─ SQLite database file persisted
  │
  ├─→ ViewModel recreated
  │   └─ Queries re-execute
  │
  ├─→ Data loaded from database
  │   └─ All flows reactivated
  │
  └─→ UI populated with data
      └─ App appears as before

════════════════════════════════════════════════════════════════╝
```

---

## 🔗 Dependency Injection Diagram

```
DEPENDENCY INJECTION - Factory Pattern
═══════════════════════════════════════════════════════════════════

MainActivity
    │
    ├─ getDatabase()
    │  └─ Room.databaseBuilder()
    │     ├─ MemberDao instance
    │     ├─ SavingsDao instance
    │     └─ LoanDao instance
    │
    └─ ViewModelProvider with Factory
       │
       └─ MicroFinanceViewModelFactory
          │
          ├─ Constructor receives:
          │  ├─ memberRepository
          │  │  └─ MemberRepository(memberDao)
          │  ├─ savingsRepository
          │  │  └─ SavingsRepository(savingsDao)
          │  └─ loanRepository
          │     └─ LoanRepository(loanDao)
          │
          └─ create() method:
             │
             ├─ Creates MemberViewModel(memberRepository)
             ├─ Creates SavingsViewModel(savingsRepository)
             └─ Creates LoanViewModel(loanRepository)
             
             Each ViewModel receives its dependency
             
             Result: Decoupled, testable architecture
```

---

**Note:** These diagrams provide complete visual representation of the system architecture, data flows, and state management patterns used in Mahila Shakti Unnati application.


