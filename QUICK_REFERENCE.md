# Mahila Shakti Unnati - Visual Quick Reference

## 🎯 Project at a Glance

```
╔════════════════════════════════════════════════════════════════════════════╗
║               MAHILA SHAKTI UNNATI - MICROFINANCE APP                      ║
║                                                                             ║
║  Purpose: Manage women's self-help group finances efficiently              ║
║  Platform: Android (API 24+)                                               ║
║  Technology: Kotlin + Jetpack Compose + Room Database                      ║
║  Architecture: MVVM + Repository Pattern                                   ║
╚════════════════════════════════════════════════════════════════════════════╝
```

---

## 📱 Three Main Tabs

```
┌──────────────────────────────────────────────────────────────────┐
│              TABBED INTERFACE - 3 Main Sections                  │
├──────────┬──────────────┬──────────────────────────────────────┤
│ Dashboard│   Members    │          Loans                         │
└──────────┴──────────────┴──────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│ TAB 1: DASHBOARD 📊 - Financial Overview                        │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Summary Cards:                                          │  │
│  │  ┌──────────────┐  ┌──────────────┐                     │  │
│  │  │ Members: 5   │  │ Active: 5    │                     │  │
│  │  └──────────────┘  └──────────────┘                     │  │
│  │  ┌──────────────┐  ┌──────────────┐                     │  │
│  │  │ Savings:     │  │ Outstanding: │                     │  │
│  │  │ ₹25,000      │  │ ₹50,000      │                     │  │
│  │  └──────────────┘  └──────────────┘                     │  │
│  └──────────────────────────────────────────────────────────┘  │
│                                                                  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  🔍 Search Members: [________________]                   │  │
│  └──────────────────────────────────────────────────────────┘  │
│                                                                  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Member Breakdown:                                       │  │
│  │  • Priya - Savings: ₹5,000 | Loans: ₹11,200            │  │
│  │  • Anjali - Savings: ₹8,000 | Loans: ₹15,000           │  │
│  │  • Divya - Savings: ₹12,000 | Loans: ₹24,000           │  │
│  └──────────────────────────────────────────────────────────┘  │
│                                                                  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │ [📱 Share WhatsApp] [💬 Share] [📎 Copy]                │  │
│  └──────────────────────────────────────────────────────────┘  │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│ TAB 2: MEMBERS 👥 - Member Management                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  🔍 Search Members: [________________]  [+] FAB Button          │
│                                                                  │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │ 👤 Priya Sharma        ✓ Add shown when on this tab       │ │
│  │    9876543210                                              │ │
│  ├────────────────────────────────────────────────────────────┤ │
│  │ 👤 Anjali Patel                                            │ │
│  │    9123456789                                              │ │
│  ├────────────────────────────────────────────────────────────┤ │
│  │ 👤 Divya Singh                                             │ │
│  │    9555555555                                              │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                  │
│  Clicking [+] FAB shows dialog:                                 │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │           Add Member Dialog                               │ │
│  │  ─────────────────────────────────────────────────────    │ │
│  │  Name:        [_________________________]                 │ │
│  │  Phone:       [_________________________]                 │ │
│  │  Photo URI:   [_________________________] (optional)       │ │
│  │                                                            │ │
│  │  [Add Button]          [Cancel Button]                    │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────┐
│ TAB 3: LOANS 💳 - Loan Tracking                                │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌────────────────────────────────────────────────────────────┐ │
│  │ 👤 Priya Sharma                                            │ │
│  │    Principal: ₹10,000                                      │ │
│  │    Rate: 12%  |  Duration: 12 months                       │ │
│  │    Status: Outstanding  ❌ (in red)                        │ │
│  ├────────────────────────────────────────────────────────────┤ │
│  │ 👤 Anjali Patel                                            │ │
│  │    Principal: ₹5,000                                       │ │
│  │    Rate: 10%  |  Duration: 6 months                        │ │
│  │    Status: Paid ✅  (in green)                             │ │
│  ├────────────────────────────────────────────────────────────┤ │
│  │ 👤 Divya Singh                                             │ │
│  │    Principal: ₹15,000                                      │ │
│  │    Rate: 15%  |  Duration: 18 months                       │ │
│  │    Status: Outstanding ❌  (in red)                        │ │
│  └────────────────────────────────────────────────────────────┘ │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🗄️ Database Structure

```
┌─────────────────────────────────────────────────────────┐
│                    SQLITE DATABASE                      │
│            micro_finance_database (local)               │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  MEMBERS TABLE (Primary)                               │
│  ┌───────────────────────────────┐                     │
│  │ id (PK) | name | phone | photo│                     │
│  ├─────────────────────────────────┤                   │
│  │ 1  | Priya   | 987... | null   │                   │
│  │ 2  | Anjali  | 912... | uri1   │                   │
│  │ 3  | Divya   | 955... | null   │                   │
│  └─────────────────────────────────┘                   │
│           ↓ 1-to-Many ↓                                │
│  ┌──────────────────────────────────┐                  │
│  │  SAVINGS TABLE              LOAN TABLE              │
│  │  (Member Foreign Keys)      (Member Foreign Keys)   │
│  ├──────────────────┐  ┌──────────────────────────┐   │
│  │ id | member | amt│  │ id | member | principal  │   │
│  │ 1  | 1      | 1K │  │ 1  | 1      | 10,000    │   │
│  │ 2  | 2      | 2K │  │ 2  | 2      | 5,000     │   │
│  │ 3  | 1      | 1.5K│  │ 3  | 3      | 15,000    │   │
│  └────────────────────  └──────────────────────────┘   │
│                                                         │
│  Foreign Keys with CASCADE Delete:                     │
│  ├─ savings.memberId → members.id                      │
│  └─ loans.memberId → members.id                        │
│    (Deleting member auto-deletes savings & loans)      │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

---

## 🧮 Key Calculations

```
╔═══════════════════════════════════════════════════════════════════╗
║              CALCULATION FORMULAS USED                            ║
╠═══════════════════════════════════════════════════════════════════╣
║                                                                   ║
║  1. SIMPLE INTEREST (Loan)                                        ║
║     SI = (Principal × Rate% × Time) / 100                         ║
║     Example: (10,000 × 12 × 1) / 100 = 1,200                    ║
║                                                                   ║
║  2. TOTAL REPAYMENT AMOUNT                                        ║
║     Total = Principal + Simple Interest                           ║
║     Example: 10,000 + 1,200 = 11,200                             ║
║                                                                   ║
║  3. MONTHLY EMI                                                   ║
║     EMI = Total Amount / Number of Months                         ║
║     Example: 11,200 / 12 = 933.33                                ║
║                                                                   ║
║  4. TOTAL OUTSTANDING LOANS                                       ║
║     = Σ (Principal + Interest) where isPaid = false              ║
║     Only unpaid loans + their interest                            ║
║                                                                   ║
║  5. TOTAL SAVINGS                                                 ║
║     = Σ Amount where status = "Paid"                              ║
║     Only confirmed savings (Pending excluded)                     ║
║                                                                   ║
║  6. MEMBER-WISE CALCULATIONS                                      ║
║     Member Savings = Σ Member's Paid Savings                     ║
║     Member Loans = Σ (Principal + Interest) for unpaid loans     ║
║                                                                   ║
╚═══════════════════════════════════════════════════════════════════╝
```

---

## ✅ All Validations at a Glance

```
╔══════════════════════════════════════════════════════════════╗
║                    VALIDATION RULES                         ║
╠══════════════════════════════════════════════════════════════╣
║                                                              ║
║  MEMBER VALIDATION:                                          ║
║  ✗ Name cannot be blank                                      ║
║  ✗ Phone cannot be blank                                     ║
║  ✓ Photo is optional                                         ║
║                                                              ║
║  SAVINGS VALIDATION:                                         ║
║  ✗ Amount must be > 0                                        ║
║  ✗ Member ID must be valid                                   ║
║  ✓ Status: "Paid" or "Pending"                               ║
║                                                              ║
║  LOAN VALIDATION:                                            ║
║  ✗ Principal must be > 0                                     ║
║  ✗ Interest must be 0-100%                                   ║
║  ✗ Duration must be 1-360 months (1-30 years)               ║
║  ✗ Member ID must be valid                                   ║
║  ✗ CRITICAL: Only ONE unpaid loan per member allowed        ║
║  ✓ Can have many paid loans                                  ║
║                                                              ║
║  SEARCH VALIDATION:                                          ║
║  ✓ Case-insensitive name search                              ║
║  ✓ Phone digit matching                                      ║
║  ✓ Real-time filtering                                       ║
║                                                              ║
╚══════════════════════════════════════════════════════════════╝
```

---

## 🔄 Data Flow Summary

```
╔════════════════════════════════════════════════════════════════╗
║             TYPICAL DATA FLOW - ADD MEMBER EXAMPLE             ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  User clicks FAB on Members Tab                               ║
║          ↓                                                     ║
║  Dialog pops up with form fields                              ║
║          ↓                                                     ║
║  User fills: Name="Priya", Phone="9876543210"                 ║
║          ↓                                                     ║
║  User clicks "Add" button                                     ║
║          ↓                                                     ║
║  Dialog validates (name ≠ blank && phone ≠ blank)             ║
║          ↓                                                     ║
║  Passes validation → Call memberViewModel.addMember()        ║
║          ↓                                                     ║
║  ViewModel launches coroutine → memberRepository.insert()    ║
║          ↓                                                     ║
║  Repository calls → memberDao.insert(member)                 ║
║          ↓                                                     ║
║  Room converts to SQL INSERT → Database                      ║
║          ↓                                                     ║
║  Database returns new row with auto-generated ID            ║
║          ↓                                                     ║
║  memberDao.getAllMembers() Flow emits updated list           ║
║          ↓                                                     ║
║  ViewModel's allMembers StateFlow receives it                ║
║          ↓                                                     ║
║  Compose components collecting allMembers recompose          ║
║          ↓                                                     ║
║  UI renders "Priya" in member list with person icon          ║
║          ↓                                                     ║
║  Toast shows: "Member added successfully"                    ║
║          ↓                                                     ║
║  Dialog closes                                                ║
║          ↓                                                     ║
║  Dashboard updates automatically:                             ║
║  ✓ Member count increases to 5                               ║
║  ✓ New member appears in breakdown                           ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

## 📊 Business Rules Overview

```
RULE 1: ONE UNPAID LOAN PER MEMBER
┌────────────────────────────────────┐
│ Member tries to get loan while     │
│ already having unpaid loan:        │
│                                    │
│ ✗ REJECTED                         │
│   "Member already has unpaid loan" │
│                                    │
│ Must repay first, THEN:            │
│ ✓ ACCEPTED                         │
└────────────────────────────────────┘

RULE 2: SAVINGS ONLY COUNT WHEN PAID
┌────────────────────────────────────┐
│ Savings in "Pending" status        │
│ NOT INCLUDED in totals             │
│                                    │
│ ₹1,000 Paid    ✓ Counted           │
│ ₹2,000 Pending ✗ Not Counted       │
│ ₹3,000 Paid    ✓ Counted           │
│ ─────────                          │
│ TOTAL = ₹4,000 (Pending excluded)  │
│                                    │
│ Must be marked "Paid" to count     │
└────────────────────────────────────┘

RULE 3: CASCADE DELETE
┌────────────────────────────────────┐
│ Deleting member automatically:     │
│ ✓ Deletes all member's savings    │
│ ✓ Deletes all member's loans      │
│ ✗ No orphaned records              │
│                                    │
│ Clean database maintenance         │
└────────────────────────────────────┘

RULE 4: INTEREST IS SIMPLE INTEREST
┌────────────────────────────────────┐
│ All calculations use:              │
│ SI = (P × R × T) / 100             │
│                                    │
│ NOT compound interest              │
│ NOT daily interest                 │
│ NOT monthly interest               │
│                                    │
│ Simple calculation model           │
└────────────────────────────────────┘

RULE 5: TIME IN MONTHS
┌────────────────────────────────────┐
│ Loan duration ALWAYS in months     │
│ Minimum: 1 month                   │
│ Maximum: 360 months (30 years)     │
│                                    │
│ Convert if needed to months        │
└────────────────────────────────────┘
```

---

## 🛠️ Technology Stack Visual

```
┌─────────────────────────────────────────────────────────────────┐
│                    ANDROID APP STACK                            │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Presentation Layer                                      │  │
│  │  ─────────────────────────────────────────────────────   │  │
│  │  • Jetpack Compose (Declarative UI)                     │  │
│  │  • Material3 Design System                               │  │
│  │  • TabRow, Cards, Dialogs, FloatingActionButton         │  │
│  │  • Real-time recomposition                               │  │
│  ├──────────────────────────────────────────────────────────┤  │
│  │  Application Layer                                       │  │
│  │  ─────────────────────────────────────────────────────   │  │
│  │  • MainActivity (Compose Root)                           │  │
│  │  • State Management (remember, StateFlow)                │  │
│  │  • Theme & Navigation                                    │  │
│  ├──────────────────────────────────────────────────────────┤  │
│  │  Business Logic Layer                                    │  │
│  │  ─────────────────────────────────────────────────────   │  │
│  │  • ViewModels (MVVM)                                     │  │
│  │    - MemberViewModel                                     │  │
│  │    - SavingsViewModel                                    │  │
│  │    - LoanViewModel                                       │  │
│  │  • State: StateFlow & SharedFlow                         │  │
│  │  • Coroutines for async operations                       │  │
│  ├──────────────────────────────────────────────────────────┤  │
│  │  Data Access Layer                                       │  │
│  │  ─────────────────────────────────────────────────────   │  │
│  │  • Repositories (Data abstraction)                       │  │
│  │  • DAOs (Data Access Objects)                            │  │
│  │  • Room ORM (Object-Relational Mapping)                  │  │
│  │  • Kotlin Flow (Reactive streams)                        │  │
│  ├──────────────────────────────────────────────────────────┤  │
│  │  Persistence Layer                                       │  │
│  │  ─────────────────────────────────────────────────────   │  │
│  │  • SQLite Database (Local storage)                       │  │
│  │  • micro_finance_database                                │  │
│  │  • 3 tables: members, savings, loans                     │  │
│  │  • Foreign key constraints & indexes                     │  │
│  │                                                           │  │
│  └──────────────────────────────────────────────────────────┘  │
│                                                                  │
│  Framework: Android SDK 24+                                     │
│  Language: Kotlin 1.9.24                                        │
│  Build System: Gradle with Kotlin DSL                           │
│  Dependencies: AndroidX, Room, Coroutines, Compose             │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🎯 Feature Checklist

```
✅ IMPLEMENTED FEATURES

Member Management:
  ✓ Add member (with dialog form)
  ✓ View members (elegant card layout)
  ✓ Search members (real-time filtering)
  ✓ Edit member (via update operation)
  ✓ Delete member (with cascade delete)
  ✓ Optional photo URI storage

Loan Management:
  ✓ Create loans (with validation)
  ✓ View all loans (card list)
  ✓ Calculate interest (simple interest)
  ✓ Calculate EMI (monthly payment)
  ✓ Mark loan as paid
  ✓ Update loan details
  ✓ Delete loans
  ✓ One unpaid loan per member enforced

Savings Tracking:
  ✓ Record savings (with status)
  ✓ Filter by member
  ✓ Calculate member totals
  ✓ Only count "Paid" savings

Financial Dashboard:
  ✓ Total members count
  ✓ Total savings aggregate
  ✓ Outstanding loans calculation
  ✓ Member-wise breakdown
  ✓ Real-time updates

Sharing & Reporting:
  ✓ Share on WhatsApp
  ✓ Share via any app
  ✓ Copy to clipboard
  ✓ Formatted summary text

UI/UX Features:
  ✓ Material3 design
  ✓ Dark mode support
  ✓ Real-time search
  ✓ Toast notifications
  ✓ Dialog forms
  ✓ Floating Action Button
  ✓ Responsive layout
  ✓ Color-coded status

Technical:
  ✓ MVVM architecture
  ✓ Room database
  ✓ Coroutines async
  ✓ Kotlin Flow/StateFlow
  ✓ Foreign key constraints
  ✓ Input validation
  ✓ Error handling
  ✓ Unit tests
  ✓ Integration tests
```

---

## 📱 Screen Navigation

```
Application Launch
    ↓
MainActivity
    ├─→ 📊 Dashboard Tab (Default)
    │   ├─→ View summary cards
    │   ├─→ Search members
    │   ├─→ See member breakdown
    │   └─→ Share financial data
    │
    ├─→ 👥 Members Tab
    │   ├─→ View member list
    │   ├─→ Search by name/phone
    │   ├─→ Click FAB → Add Member Dialog
    │   │   ├─→ Fill form
    │   │   ├─→ Validate
    │   │   └─→ Add to database
    │   └─→ List updates in real-time
    │
    └─→ 💳 Loans Tab
        ├─→ View all loans
        ├─→ See member names
        ├─→ View loan status
        ├─→ See calculations
        └─→ List updates when loans added/modified
```

---

## 🔐 Data Security Model

```
╔═══════════════════════════════════════════════════════════╗
║              DATA PROTECTION MECHANISMS                   ║
╠═══════════════════════════════════════════════════════════╣
║                                                           ║
║  1. DATABASE CONSTRAINTS                                  ║
║     ✓ Foreign keys prevent invalid references             ║
║     ✓ Primary keys ensure uniqueness                      ║
║     ✓ Indexes speed up queries                            ║
║     ✓ CASCADE delete prevents orphans                     ║
║                                                           ║
║  2. INPUT VALIDATION                                      ║
║     ✓ Non-empty checks for name, phone                    ║
║     ✓ Range validation for amounts, rates                 ║
║     ✓ Type safety through Kotlin                          ║
║                                                           ║
║  3. BUSINESS RULES                                        ║
║     ✓ One unpaid loan per member enforced                 ║
║     ✓ Amount > 0 validation                               ║
║     ✓ Interest 0-100% bounds checking                     ║
║                                                           ║
║  4. LOCAL STORAGE                                         ║
║     ✓ SQLite database on device                           ║
║     ✓ No cloud transmission (privacy)                     ║
║     ✓ Encrypted device storage (via OS)                   ║
║     ✓ Android backup agent configured                     ║
║                                                           ║
║  5. ERROR HANDLING                                        ║
║     ✓ Try-catch with graceful degradation                 ║
║     ✓ User-friendly error messages                        ║
║     ✓ Logging for debugging                               ║
║                                                           ║
╚═══════════════════════════════════════════════════════════╝
```

---

## 🎓 How to Use These Diagrams

```
When you need to:                        Look at this:
────────────────────────────────────────────────────────
Explain to someone what the app does    → Three Main Tabs diagram
Show database structure                 → Database Structure diagram
Explain calculations                    → Key Calculations diagram
Understand data flow                    → Data Flow Summary diagram
Remember all validations                → All Validations diagram
See technology stack                    → Technology Stack diagram
Review all features                     → Feature Checklist
Navigate the app                        → Screen Navigation diagram
Understand data security                → Data Security Model diagram
```

---

---

## ➕ ADD, DELETE, MODIFY OPERATIONS (NEW!)

```
╔═════════════════════════════════════════════════════════════╗
║        QUICK GUIDE: ADD, DELETE, MODIFY FEATURES           ║
╠═════════════════════════════════════════════════════════════╣
║                                                             ║
║  ACCESS POINTS FOR ALL OPERATIONS:                         ║
║                                                             ║
║  1. Floating Action Button (FAB) → Quick Add               ║
║     Location: Bottom-right of screen                       ║
║     Shows on: Members, Savings, Loans tabs                ║
║                                                             ║
║  2. Action Cards → Edit/Delete Icons                       ║
║     Location: Right side of each member/savings/loan card  ║
║     Icons: [✏️ Edit] [🗑️ Delete]                           ║
║                                                             ║
║  3. Action Menu (for future expansion)                     ║
║     menus/members_actions_menu.xml                         ║
║     menus/savings_actions_menu.xml                         ║
║     menus/loans_actions_menu.xml                           ║
║                                                             ║
╚═════════════════════════════════════════════════════════════╝
```

### ➕ ADD OPERATIONS

```
┌─────────────────────────────────────────────┐
│ ADD MEMBER                                  │
├─────────────────────────────────────────────┤
│  1. Navigate to Members Tab                 │
│  2. Click [+] FAB button                    │
│  3. Dialog appears with form:               │
│     • Name (Required)                       │
│     • Phone (Required)                      │
│     • Photo URI (Optional)                  │
│  4. Fill in fields                          │
│  5. Click "Add" button                      │
│  6. Toast: "Member added successfully"      │
│  7. Member appears in list                  │
│  8. Dialog closes                           │
│                                             │
│  ✓ Data saved to database                   │
│  ✓ Dashboard updates automatically          │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ ADD SAVINGS                                 │
├─────────────────────────────────────────────┤
│  1. Navigate to Savings Tab                 │
│  2. Click [+] FAB button                    │
│  3. Dialog appears with form:               │
│     • Member (Required - dropdown)          │
│     • Amount (Required - numeric)           │
│     • Status (Required - Paid/Pending)      │
│  4. Select member from dropdown             │
│  5. Enter amount in rupees                  │
│  6. Choose status (default: Paid)           │
│  7. Click "Add" button                      │
│  8. Toast: "Savings added successfully"     │
│  9. Savings record appears in list          │
│                                             │
│  ✓ Data saved to database                   │
│  ✓ Total savings updated                    │
│  ✓ Only "Paid" counted in totals            │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ ADD LOAN                                    │
├─────────────────────────────────────────────┤
│  1. Navigate to Loans Tab                   │
│  2. Click [+] FAB button                    │
│  3. Dialog appears with form:               │
│     • Member (Required - dropdown)          │
│     • Principal (Required - numeric)        │
│     • Interest Rate (Required - %)          │
│     • Time Period (Required - months)       │
│  4. Select member from dropdown             │
│  5. Enter principal amount                  │
│  6. Enter interest rate annually            │
│  7. Enter duration in months                │
│  8. Click "Add" button                      │
│  9. Interest calculated automatically       │
│  10. Loan status: "Outstanding"             │
│  11. Total with interest displayed          │
│                                             │
│  ✓ Data saved to database                   │
│  ✓ Outstanding loans updated                │
│  ✓ Interest computed: SI = P×R×T/100       │
└─────────────────────────────────────────────┘
```

### ✏️ EDIT (MODIFY) OPERATIONS

```
┌─────────────────────────────────────────────┐
│ EDIT MEMBER                                 │
├─────────────────────────────────────────────┤
│  1. Navigate to Members Tab                 │
│  2. Find member in list                     │
│  3. Click [✏️] Edit icon on card            │
│  4. "Edit Member" dialog appears            │
│  5. Pre-filled current values:              │
│     • Name                                  │
│     • Phone                                 │
│     • Photo URI                             │
│  6. Modify any field                        │
│  7. Click "Update" button                   │
│  8. Toast: "Member updated successfully"    │
│  9. Card refreshes with new data            │
│                                             │
│  ✓ Changes saved to database                │
│  ✓ All related records updated              │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ EDIT SAVINGS                                │
├─────────────────────────────────────────────┤
│  1. Navigate to Savings Tab                 │
│  2. Find savings record in list             │
│  3. Click [✏️] Edit icon on card            │
│  4. "Edit Savings" dialog appears           │
│  5. Pre-filled current values:              │
│     • Member (dropdown)                     │
│     • Amount (numeric)                      │
│     • Status (Paid/Pending)                 │
│  6. Modify any field                        │
│  7. Click "Update" button                   │
│  8. Toast: "Savings updated successfully"   │
│  9. Card refreshes with new data            │
│                                             │
│  ✓ Changes saved to database                │
│  ✓ Totals recalculated                      │
│  ✓ Dashboard updates                        │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ EDIT LOAN                                   │
├─────────────────────────────────────────────┤
│  1. Navigate to Loans Tab                   │
│  2. Find loan in list                       │
│  3. Click [✏️] Edit icon on card            │
│  4. "Edit Loan" dialog appears              │
│  5. Pre-filled current values:              │
│     • Member (dropdown)                     │
│     • Principal (numeric)                   │
│     • Interest Rate (%)                     │
│     • Time Period (months)                  │
│  6. Modify any field                        │
│  7. Interest recalculates automatically     │
│  8. Click "Update" button                   │
│  9. Toast: "Loan updated successfully"      │
│  10. Card refreshes with new calculations   │
│                                             │
│  ✓ Changes saved to database                │
│  ✓ Interest recalculated                    │
│  ✓ Paid status unaffected                   │
│  ✓ Outstanding loans updated                │
└─────────────────────────────────────────────┘
```

### 🗑️ DELETE OPERATIONS

```
┌─────────────────────────────────────────────┐
│ DELETE MEMBER                               │
├─────────────────────────────────────────────┤
│  1. Navigate to Members Tab                 │
│  2. Find member in list                     │
│  3. Click [🗑️] Delete icon on card         │
│  4. Confirmation dialog appears:            │
│     "Delete [Name]?                         │
│      This will also delete all              │
│      associated savings and loans."         │
│  5. Click "Delete" to confirm               │
│  6. Toast: "Member deleted successfully"    │
│  7. Member removed from list                │
│                                             │
│  ⚠️  CASCADING DELETE:                      │
│  • All member's savings deleted             │
│  • All member's loans deleted               │
│  • All financial data for member removed    │
│  • WARNING: Cannot be undone!               │
│                                             │
│  ✓ Changes saved to database                │
│  ✓ Dashboard updates                        │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ DELETE SAVINGS                              │
├─────────────────────────────────────────────┤
│  1. Navigate to Savings Tab                 │
│  2. Find savings record in list             │
│  3. Click [🗑️] Delete icon on card         │
│  4. Confirmation dialog appears:            │
│     "Delete this savings record?"           │
│  5. Click "Delete" to confirm               │
│  6. Toast: "Savings deleted successfully"   │
│  7. Record removed from list                │
│                                             │
│  ✓ Only that savings record deleted         │
│  ✓ Member record remains                    │
│  ✓ Other savings unaffected                 │
│  ✓ Totals recalculated                      │
│  ✓ Dashboard updates                        │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ DELETE LOAN                                 │
├─────────────────────────────────────────────┤
│  1. Navigate to Loans Tab                   │
│  2. Find loan in list                       │
│  3. Click [🗑️] Delete icon on card         │
│  4. Confirmation dialog appears:            │
│     "Delete this loan?"                     │
│  5. Click "Delete" to confirm               │
│  6. Toast: "Loan deleted successfully"      │
│  7. Loan removed from list                  │
│                                             │
│  ✓ Only that loan record deleted            │
│  ✓ Member record remains                    │
│  ✓ Other loans unaffected                   │
│  ✓ Outstanding loans recalculated           │
│  ✓ Dashboard updates                        │
└─────────────────────────────────────────────┘
```

### 🎯 OTHER ACTION BUTTONS

```
┌─────────────────────────────────────────────┐
│ MARK LOAN AS PAID                           │
├─────────────────────────────────────────────┤
│  1. Navigate to Loans Tab                   │
│  2. Find outstanding loan (Status: Red)     │
│  3. Loan shows "Mark as Paid" button        │
│  4. Click "Mark as Paid" button             │
│  5. Status changes immediately:             │
│     From: "Status: Outstanding" (Red)       │
│     To: "Status: Paid ✓" (Green)            │
│  6. Button disappears (already paid)        │
│  7. Outstanding loans total updates         │
│  8. Dashboard updates                       │
│                                             │
│  ✓ No confirmation needed                   │
│  ✓ Changes saved to database                │
│  ✓ Financial calculations updated           │
└─────────────────────────────────────────────┘
```

### 🔍 SEARCH & FILTER

```
┌─────────────────────────────────────────────┐
│ SEARCH MEMBERS                              │
├─────────────────────────────────────────────┤
│  1. Navigate to Members Tab                 │
│  2. Look for search field: "Search Members" │
│  3. Type member name or phone               │
│  4. Results filter in REAL-TIME             │
│  5. Only matching members shown             │
│  6. Clear field to see all                  │
│                                             │
│  Search works by:                           │
│  • Member name (case-insensitive)           │
│  • Phone number (digit matching)            │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ FILTER SAVINGS BY STATUS                    │
├─────────────────────────────────────────────┤
│  1. Navigate to Savings Tab (or Dashboard)  │
│  2. Look for action menu option             │
│  3. "Filter by Status" menu item            │
│  4. Choose:                                 │
│     • Paid only                             │
│     • Pending only                          │
│     • All                                   │
│  5. List updates to show selection          │
│                                             │
│  Note: Dashboard totals only count "Paid"   │
└─────────────────────────────────────────────┘

┌─────────────────────────────────────────────┐
│ FILTER LOANS BY STATUS                      │
├─────────────────────────────────────────────┤
│  1. Navigate to Loans Tab                   │
│  2. Look for action menu option             │
│  3. Choose:                                 │
│     • View All Loans                        │
│     • Pending Loans Only                    │
│     • Paid Loans Only                       │
│  4. List updates to show selection          │
│                                             │
│  Note: Outstanding loans still calculated  │
│        for pending loans only               │
└─────────────────────────────────────────────┘
```

### 📊 VALIDATION RULES

```
Member Add/Edit:
  ✗ Name cannot be empty
  ✗ Phone cannot be empty
  ✓ Photo is optional
  ✓ Any non-empty values accepted

Savings Add/Edit:
  ✗ Amount must be numeric
  ✗ Amount must be > 0
  ✗ Member must be selected
  ✓ Status: "Paid" or "Pending"

Loan Add/Edit:
  ✗ Principal must be numeric
  ✗ Principal must be > 0
  ✗ Interest Rate must be 0-100%
  ✗ Time Period must be 1-360 months
  ✗ Member must be selected
  ✓ Only ONE unpaid loan per member
```

---

**Documentation Version:** 1.1 (Updated with Add/Delete/Modify)
**Created:** May 6, 2026  
**Updated:** May 7, 2026
**For Quick Reference - Print Friendly** 📋


