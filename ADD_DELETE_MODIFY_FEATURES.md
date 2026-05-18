# Add, Delete, Modify - Complete Feature Guide

## Overview
The Mahila Shakti Unnati application now includes comprehensive Add, Delete, and Modify (Edit) features for managing Members, Savings, and Loans. This guide explains all available operations.

---

## 1. MEMBERS MANAGEMENT

### Add Member
**Location:** Members Tab → Floating Action Button (FAB) or Members Actions Menu

**Steps:**
1. Navigate to the **Members** tab
2. Click the **"+" (Add)** button at the bottom right
3. Fill in the following details:
   - **Name:** Member's full name (Required)
   - **Phone:** Contact number (Required)
   - **Photo URI:** Optional photo link (Optional)
4. Click **"Add"** to save

**Default State:** New members are added to the active member list

---

### Modify Member
**Location:** Members Tab → Click Edit icon on member card

**Steps:**
1. Navigate to the **Members** tab
2. Find the member you want to edit
3. Click the **Edit (✏️)** icon on the member's card
4. Update any of the following:
   - **Name:** Member's name
   - **Phone:** Contact number
   - **Photo URI:** Photo link
5. Click **"Update"** to save changes

---

### Delete Member
**Location:** Members Tab → Click Delete icon on member card

**Steps:**
1. Navigate to the **Members** tab
2. Find the member you want to delete
3. Click the **Delete (🗑️)** icon on the member's card
4. A confirmation dialog will appear
5. Confirm deletion

**Important:** Deleting a member will automatically delete all associated:
- Savings records
- Loan records
- All related financial data

---

## 2. SAVINGS MANAGEMENT

### Add Savings
**Location:** Savings Tab → Floating Action Button (FAB) or Savings Actions Menu

**Steps:**
1. Navigate to the **Savings** tab
2. Click the **"+" (Add)** button at the bottom right
3. Fill in the following details:
   - **Member:** Select from dropdown list (Required)
   - **Amount:** Savings amount in rupees (Required)
   - **Status:** Choose "Paid" or "Pending" (Required)
4. Click **"Add"** to save

**Default Status:** Defaults to "Paid"

---

### Modify Savings
**Location:** Savings Tab → Click Edit icon on savings card

**Steps:**
1. Navigate to the **Savings** tab
2. Find the savings record you want to edit
3. Click the **Edit (✏️)** icon on the card
4. Update any of the following:
   - **Member:** Change associated member
   - **Amount:** Update savings amount
   - **Status:** Change between "Paid" and "Pending"
5. Click **"Update"** to save changes

---

### Delete Savings
**Location:** Savings Tab → Click Delete icon on savings card

**Steps:**
1. Navigate to the **Savings** tab
2. Find the savings record you want to delete
3. Click the **Delete (🗑️)** icon on the card
4. Confirm deletion in the dialog

**Impact:** Only the specific savings record is deleted, member data remains intact

---

## 3. LOANS MANAGEMENT

### Add Loan
**Location:** Loans Tab → Floating Action Button (FAB) or Loans Actions Menu

**Steps:**
1. Navigate to the **Loans** tab
2. Click the **"+" (Add)** button at the bottom right
3. Fill in the following details:
   - **Member:** Select from dropdown list (Required)
   - **Principal Amount:** Original loan amount (Required)
   - **Interest Rate (%):** Annual interest rate (Required)
   - **Time Period (months):** Loan duration (Required)
4. Click **"Add"** to save

**Calculation:** Total with Interest = Principal + (Principal × Interest Rate × Time Period / 1200)

---

### Modify Loan
**Location:** Loans Tab → Click Edit icon on loan card

**Steps:**
1. Navigate to the **Loans** tab
2. Find the loan you want to edit
3. Click the **Edit (✏️)** icon on the card
4. Update any of the following:
   - **Member:** Change associated member
   - **Principal Amount:** Update principal
   - **Interest Rate (%):** Change interest rate
   - **Time Period (months):** Modify duration
5. Click **"Update"** to save changes

**Note:** Updating does not affect paid status

---

### Delete Loan
**Location:** Loans Tab → Click Delete icon on loan card

**Steps:**
1. Navigate to the **Loans** tab
2. Find the loan you want to delete
3. Click the **Delete (🗑️)** icon on the card
4. Confirm deletion in the dialog

**Impact:** Only the specific loan record is deleted

---

### Mark Loan as Paid
**Location:** Loans Tab → Active loans with "Mark as Paid" button

**Steps:**
1. Navigate to the **Loans** tab
2. Find the outstanding loan
3. Click the **"Mark as Paid"** button at the bottom of the card
4. Status automatically updates to "Paid ✓"

**Impact:** Loan is no longer counted in "Outstanding Loans" summary

---

## 4. SEARCH & FILTER

### Search Members
1. Navigate to **Members** tab
2. Use the search field at the top
3. Enter member name or phone number
4. Results filter in real-time

### Search Savings
1. Savings are displayed with member names
2. You can identify which member owns each savings record

### Search Loans
1. Loans are displayed with member names
2. Status clearly shows "Outstanding" or "Paid ✓"

---

## 5. DASHBOARD FEATURES

### Financial Summary
The **Dashboard** tab shows:
- **Total Members:** Count of all members
- **Active Members:** Count after filtering by search
- **Total Savings:** Sum of all savings records
- **Outstanding Loans:** Sum of unpaid loans

### Member Breakdown
- Individual savings and loan totals for each member
- Real-time calculations based on all records

### Share Features
- **Share on WhatsApp:** Send summary directly to WhatsApp
- **Share Summary:** Share via any app (Email, SMS, etc.)
- **Copy Summary:** Copy to clipboard for manual sharing

---

## 6. DATA VALIDATION

### Members
- ✅ Name: Required, non-empty
- ✅ Phone: Required, non-empty
- ✅ Photo URI: Optional

### Savings
- ✅ Member: Required, must be selected
- ✅ Amount: Required, numeric value
- ✅ Status: Required, "Paid" or "Pending"

### Loans
- ✅ Member: Required, must be selected
- ✅ Principal: Required, numeric value
- ✅ Interest Rate: Required, numeric percentage
- ✅ Time Period: Required, numeric months

---

## 7. ACTION MENUS

### Members Actions Menu
- Add Member
- View All Members
- Member Statistics

### Savings Actions Menu
- Add Savings
- View All Savings
- Savings Report
- Filter by Status

### Loans Actions Menu
- Add Loan
- View All Loans
- Loan Report
- Pending Loans Only
- Paid Loans Only

---

## 8. IMPORTANT NOTES

### Data Persistence
- All data is saved to the local SQLite database
- Changes are permanent and immediately reflected in UI
- Database persists across app restarts

### Error Handling
- Invalid inputs show validation messages
- Empty required fields prevent save operations
- Toast messages confirm successful operations

### Cascading Deletes
- **Member Deletion:** Also deletes all associated savings and loans
- **Savings/Loan Deletion:** Only deletes that specific record

### Calculations
- Savings totals: Sum of all savings amounts
- Loan calculations: Include both principal and computed interest
- Financial summaries: Real-time calculations

---

## 9. BEST PRACTICES

1. **Search Before Adding:** Check if member already exists
2. **Verify Before Delete:** Confirmation dialog prevents accidental deletion
3. **Regular Backups:** Consider exporting financial summaries
4. **Mark Loans as Paid:** Keep loan status updated for accurate reporting
5. **Use Descriptive Names:** Clear member names help with search and sorting

---

## 10. TROUBLESHOOTING

### Member not appearing in dropdown for Savings/Loans
- Ensure member is added first in Members tab
- Refresh the app to reload member list

### Calculations not updating
- Changes are automatic; restart app if needed
- Verify all numeric fields contain valid numbers

### Cannot delete member
- Confirm deletion dialog must be accepted
- Member may have dependent records

---

## File Structure

Menu files created for future enhancement:
- `/res/menu/members_actions_menu.xml` - Members actions
- `/res/menu/savings_actions_menu.xml` - Savings actions
- `/res/menu/loans_actions_menu.xml` - Loans actions

All features are fully integrated into:
- `MainActivity.kt` - Main UI and logic
- Data classes and ViewModels - Backend logic
- Database - SQLite persistence

---

**Last Updated:** May 7, 2026
**Version:** 1.0
**Status:** Complete and Ready for Production

