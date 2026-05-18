# Mahila Shakti Unnati - Features & Operations Quick Guide

## 🎯 All Features at a Glance

### **TAB 1: DASHBOARD** 📊
**Purpose:** Get complete financial overview

#### Operations:
1. **View Financial Summary**
   - Total Members (count)
   - Active Members (filtered)
   - Total Savings (aggregated)
   - Outstanding Loans (calculated with interest)

2. **Search Members**
   - Real-time filtering by name
   - Updates all summary cards dynamically

3. **Member Breakdown**
   - View each member's individual summary
   - Shows Savings and Loan outstanding per member

4. **Share Financial Data**
   - 📱 **Share on WhatsApp**: Direct messaging
   - 💬 **Share via Any App**: Use system chooser
   - 📎 **Copy to Clipboard**: Copy formatted text

#### Formulas Used:
```
Total Outstanding = Sum of (Principal + Interest)
Interest = (Principal × Rate% × Time in Months) / 100
Total Savings = Sum of amounts marked as "Paid"
```

---

### **TAB 2: MEMBERS** 👥
**Purpose:** Manage group members

#### Operations:

**1. Add New Member**
- ➕ Click FAB (Floating Action Button)
- Fill dialog form:
  - Name (required)
  - Phone (required)
  - Photo URI (optional)
- Click "Add"
- Get confirmation toast

**2. View All Members**
- Displays members in elegant cards
- Each card shows: Icon + Name + Phone
- Auto-updates when new member added

**3. Search Members**
- Type in search bar
- Filters by:
  - Name (case-insensitive)
  - Phone number
- Real-time results
- Shows "No members found" if no match

**4. Edit Member** (via update in other flows)
- Modify name, phone, photo
- Changes reflect immediately

**5. Delete Member** (cascade effect)
- Removes member
- Automatically deletes all member's savings
- Automatically deletes all member's loans
- Confirmation message

---

### **TAB 3: LOANS** 💳
**Purpose:** Track and manage loans

#### Operations:

**1. Create New Loan**
- Add loan with:
  - Principal amount (₹)
  - Interest rate (%)
  - Time period (months: 1-360)
  - Member selection
- Validation: No unpaid loans allowed per member

**2. View All Loans**
- Card layout showing:
  - Member name
  - Principal
  - Interest rate
  - Duration
  - Status (Paid/Outstanding)

**3. Calculate Interest**
- Simple Interest Formula: SI = (P × R × T) / 100
- Total = Principal + Interest
- Shown in loan details

**4. Calculate Monthly Payment**
- EMI = Total Amount / Time Period
- Helps plan repayment

**5. Mark Loan as Paid**
- Change status from Outstanding → Paid
- Member can then take new loan
- Update reflected in dashboard

**6. Update Loan**
- Modify loan details
- Cannot edit if member has constraint violation

**7. Delete Loan**
- Remove loan record
- Outstanding totals recalculated

---

### **SUPPORTING OPERATIONS** ⚙️

#### **SAVINGS MANAGEMENT** 💰
(Backend operations - no dedicated tab, but core features)

**1. Record Savings**
- Member ID
- Amount (₹)
- Date
- Status: "Paid" or "Pending"

**2. Filter Savings**
- Only "Paid" savings count in totals
- Member-specific calculations

**3. Update Savings**
- Modify amount, date, status
- Totals recalculate automatically

**4. Delete Savings**
- Remove record
- Dashboard updates immediately

---

## 🔢 All Calculations Explained

### **Loan Calculations**

#### Simple Interest Formula
```
SI = (Principal × Rate% × Time) / 100
Total Amount = Principal + SI

Example:
- Principal: ₹10,000
- Rate: 12% per annum
- Time: 12 months (1 year)
- SI = (10,000 × 12 × 1) / 100 = ₹1,200
- Total = ₹10,000 + ₹1,200 = ₹11,200
```

#### Monthly EMI Calculation
```
EMI = Total Amount / Number of Months

Example (from above):
- EMI = ₹11,200 / 12 = ₹933.33 per month
```

#### Total Outstanding Loans
```
= Sum of all (Principal + Interest) where isPaid = false

Example with 2 loans:
- Loan 1: ₹10,000 + ₹1,200 = ₹11,200 (Outstanding)
- Loan 2: ₹5,000 + ₹500 = ₹5,500 (Outstanding)
- Total Outstanding = ₹11,200 + ₹5,500 = ₹16,700
```

### **Savings Calculations**

#### Total Savings
```
= Sum of all amounts where status = "Paid"

Example:
- Savings 1: ₹1,000 (Paid) ✓
- Savings 2: ₹2,000 (Pending) ✗
- Savings 3: ₹1,500 (Paid) ✓
- Total = ₹1,000 + ₹1,500 = ₹2,500
```

#### Member-wise Breakdown
```
Member Savings = Sum of Paid savings for specific member
Member Loans = Total outstanding for specific member
```

---

## ✅ All Validations Enforced

### **Member Validation**
- ❌ Name cannot be blank
- ❌ Phone cannot be blank
- ✓ Photo URI optional
- ✓ Auto-generated unique ID

### **Savings Validation**
- ❌ Amount must be > 0
- ❌ Member ID must be valid
- ✓ Status: "Paid" or "Pending"
- ✓ Date: Any timestamp

### **Loan Validation**
- ❌ Principal must be > 0
- ❌ Interest rate must be 0-100%
- ❌ Time period must be 1-360 months
- ❌ Member ID must be valid
- ❌ **CRITICAL:** Only one unpaid loan per member allowed
- ✓ Any number of paid loans

---

## 🎨 UI/UX Components

### **Navigation**
- **Tab Bar** with 3 tabs
- Tab indicator (underline animation)
- Quick switching between sections

### **Input Fields**
- **Outlined TextFields** for all inputs
- **Real-time validation** feedback
- **Placeholder hints** for guidance

### **Buttons & Actions**
- **FAB** (Floating Action Button)
  - Add Member access
  - Only visible on Members tab
- **Elevated Buttons** for confirmations
- **Text Buttons** for secondary actions

### **Cards & Lists**
- **Elevated Cards** with shadows
- **Icons** for visual hierarchy
- **Row/Column layouts** for organization
- **LazyColumn** for efficient scrolling

### **Dialogs**
- **Alert Dialog** for add forms
- **Text input fields** with labels
- **Confirm/Cancel buttons**

### **Empty States**
- "No members added yet."
- "No members found." (search result)
- "No loans recorded yet."

### **Feedback**
- **Toast notifications** for actions
- **Color-coded status** (Success/Error)
- **Real-time updates** on UI

---

## 🔐 Data Model Relationships

```
MEMBERS Table (1 member)
    ↓ (1-to-Many)
    ├─→ SAVINGS Records
    └─→ LOANS Records

Foreign Key Constraints:
- If member deleted → all savings deleted (CASCADE)
- If member deleted → all loans deleted (CASCADE)
```

### **Entity Relationships**

| Relation | From | To | Type | Cardinality | On Delete |
|----------|------|----|----|-------------|-----------|
| members ↔ savings | members | savings | FK | 1-to-Many | CASCADE |
| members ↔ loans | members | loans | FK | 1-to-Many | CASCADE |

---

## 📱 State & Data Flow

### **UI State Management**
- **Compose State (remember {})**: Local UI state
- **ViewModel StateFlow**: Persistent business data
- **Reactive Recomposition**: Auto UI updates

### **Data Persistence**
- **Room Database**: SQLite backend
- **Kotlin Flow**: Reactive queries
- **Coroutines**: Async operations
- **LiveData**: Optional lifecycle awareness

---

## 🚀 How Operations Trigger

### **User Action → System Response**

```
Add Member:
User clicks FAB → Dialog shows → Type details → Click Add 
→ Validation → Insert to DB → Flow emits new data 
→ UI recomposes → Member appears in list → Toast shows

Search Members:
Type in search → Filter logic runs → Results filtered 
→ UI recomposes → Shows filtered members

Add Loan:
Select member → Enter details → Validate constraints 
→ Check for unpaid loans → Insert to DB 
→ Calculate interest → Dashboard totals update

Mark Paid:
Click on loan → Select "Mark Paid" 
→ Update isPaid = true → Save to DB 
→ Outstanding total decreases → Dashboard updates
```

---

## 💡 Key Business Rules

1. **One Unpaid Loan Per Member**
   - Cannot add loan if member has unpaid loan
   - Must mark previous as paid first

2. **Savings Only Count When "Paid"**
   - "Pending" savings not included in totals
   - Must be explicitly marked "Paid"

3. **Cascade Deletion**
   - Deleting member removes all related data
   - No orphaned records

4. **Interest Calculation**
   - Always uses Simple Interest formula
   - Based on time in months
   - Not calculated daily or monthly

5. **Currency**
   - All amounts in Indian Rupees (₹)
   - Displayed with proper formatting
   - No negative amounts allowed

---

## 🔄 Complete User Workflows

### **Workflow 1: Onboard New Member & Provide Loan**

```
Step 1: Add Member
  - Members Tab → Click FAB
  - Enter Name, Phone, optional Photo
  - Click Add → See toast confirmation

Step 2: Verify Member Added
  - Member appears in list
  - Search bar shows member found
  
Step 3: Add Savings (Optional)
  - Backend operation
  - Member now has savings record
  
Step 4: Create Loan
  - Loans Tab
  - Select member from list
  - Enter Principal, Rate, Duration
  - Click Create
  - Validation checks pass
  
Step 5: View in Dashboard
  - Dashboard updates automatically
  - Member added to breakdown
  - Outstanding loans total increases
  - Share summary with group
```

### **Workflow 2: Loan Repayment**

```
Step 1: Loan Outstanding
  - Member has active unpaid loan
  - Shown in Loans tab
  - Counted in Outstanding total
  
Step 2: Member Makes Payment
  - Verify payment received
  - Go to Loans tab
  - Find loan record
  
Step 3: Mark Loan as Paid
  - Select loan
  - Click "Mark as Paid"
  - Loan status: Outstanding → Paid
  - Color indicator changes
  
Step 4: Updates Propagate
  - Outstanding total decreases
  - Member can now take new loan
  - Dashboard summary updates
  - Savings/loan ratio improves
  
Step 5: Share Updated Summary
  - Dashboard shows improvement
  - Share via WhatsApp to group
  - All can see progress
```

### **Workflow 3: Monthly Financial Review**

```
Step 1: Open Dashboard
  - See all financial cards
  - Total Members
  - Total Savings (Paid)
  - Outstanding Loans
  
Step 2: Check Member Breakdown
  - Scroll through list
  - See individual summaries
  - Identify high savers/borrowers
  
Step 3: Search Specific Member
  - Use search bar
  - Find member profile
  - See their exact savings/loans
  
Step 4: Share Summary
  - Options: WhatsApp, Any App, or Copy
  - Group receives formatted report
  - Transparency maintained
  
Step 5: Plan Next Month
  - Based on totals
  - Identify late payers
  - Plan new loans
  - Collect pending savings
```

---

## 📊 Data Storage Examples

### **Sample Member Database**
```
ID | Name          | Phone        | Photo URI
1  | Priya Sharma  | 9876543210   | null
2  | Anjali Patel  | 9123456789   | content://...
3  | Divya Singh   | 9555555555   | null
```

### **Sample Savings Database**
```
ID | MemberId | Amount | Date      | Status
1  | 1        | 1000   | 1234567890| Paid
2  | 1        | 500    | 1234567900| Pending
3  | 2        | 2000   | 1234567910| Paid
4  | 3        | 1500   | 1234567920| Paid
```

### **Sample Loans Database**
```
ID | MemberId | Principal | Rate | Months | Paid
1  | 1        | 10000     | 12   | 12     | false
2  | 2        | 5000      | 10   | 6      | true
3  | 3        | 15000     | 15   | 18     | false
```

### **Calculation Results**
```
Member 1:
- Total Savings (Paid): ₹1,000
- Loan: ₹10,000 + (10,000×12×1)/100 = ₹11,200
- Outstanding: ₹11,200
- EMI: ₹933.33/month

Member 2:
- Total Savings (Paid): ₹2,000
- Loan: ₹5,000 + (5,000×10×0.5)/100 = ₹5,250 (PAID)
- Outstanding: ₹0
- Ready for new loan

Member 3:
- Total Savings (Paid): ₹1,500
- Loan: ₹15,000 + (15,000×15×1.5)/100 = ₹18,375
- Outstanding: ₹18,375
- EMI: ₹1,020.83/month

Dashboard Totals:
- Total Members: 3
- Active Members: 3
- Total Savings: ₹4,500
- Outstanding: ₹29,575
```

---

## 🎓 Technology Stack Summary

| Layer | Technology | Purpose |
|-------|------------|---------|
| **UI** | **Jetpack Compose** | Modern declarative UI framework |
| **Architecture** | **MVVM + Repository** | Clean architecture pattern |
| **Database** | **Room + SQLite** | Local persistence |
| **Async** | **Kotlin Coroutines** | Non-blocking operations |
| **Reactivity** | **Kotlin Flow** | Reactive streams |
| **State** | **StateFlow** | UI state management |
| **Dependency Injection** | **Factory Pattern** | ViewModel creation |
| **Testing** | **JUnit + Mockito** | Unit & integration tests |
| **Design** | **Material3** | Modern design system |

---

**Note:** This document provides a complete feature reference. For code implementation details, refer to PROJECT_SUMMARY.md


