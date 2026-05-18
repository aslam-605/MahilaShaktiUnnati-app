package com.example.mahilashaktiunnati

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.mahilashaktiunnati.data.Loan
import com.example.mahilashaktiunnati.data.Member
import com.example.mahilashaktiunnati.data.Savings
import com.example.mahilashaktiunnati.data.MicroFinanceDatabase
import com.example.mahilashaktiunnati.data.MemberRepository
import com.example.mahilashaktiunnati.data.SavingsRepository
import com.example.mahilashaktiunnati.data.LoanRepository
import com.example.mahilashaktiunnati.data.viewmodel.*
import com.example.mahilashaktiunnati.ui.theme.MahilaShaktiUnnatiTheme
import java.text.NumberFormat
import java.util.Locale
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

class MainActivity : ComponentActivity() {

    private lateinit var memberViewModel: MemberViewModel
    private lateinit var savingsViewModel: SavingsViewModel
    private lateinit var loanViewModel: LoanViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize database and repositories
        val database = MicroFinanceDatabase.getDatabase(this)
        val memberRepository = MemberRepository(database.memberDao())
        val savingsRepository = SavingsRepository(database.savingsDao())
        val loanRepository = LoanRepository(database.loanDao())
        val factory = MicroFinanceViewModelFactory(memberRepository, savingsRepository, loanRepository)

        memberViewModel = ViewModelProvider(this, factory)[MemberViewModel::class.java]
        savingsViewModel = ViewModelProvider(this, factory)[SavingsViewModel::class.java]
        loanViewModel = ViewModelProvider(this, factory)[LoanViewModel::class.java]

        setContent {
            MahilaShaktiUnnatiTheme {
                AppRoot(
                    memberViewModel = memberViewModel,
                    savingsViewModel = savingsViewModel,
                    loanViewModel = loanViewModel
                )
            }
        }
    }
}

@Composable
fun AppRoot(
    memberViewModel: MemberViewModel,
    savingsViewModel: SavingsViewModel,
    loanViewModel: LoanViewModel,
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        memberViewModel.uiMessages.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }
    LaunchedEffect(Unit) {
        savingsViewModel.uiMessages.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }
    LaunchedEffect(Unit) {
        loanViewModel.uiMessages.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    val tabs = remember {
        listOf(
            context.getString(R.string.tab_dashboard),
            context.getString(R.string.tab_members),
            context.getString(R.string.tab_savings),
            context.getString(R.string.tab_loans)
        )
    }
    var selectedTab by remember { mutableIntStateOf(0) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showAddSavingsDialog by remember { mutableStateOf(false) }
    var showAddLoanDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            when (selectedTab) {
                1 -> FloatingActionButton(onClick = { showAddDialog = true }) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Member")
                }
                2 -> FloatingActionButton(onClick = { showAddSavingsDialog = true }) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Savings")
                }
                3 -> FloatingActionButton(onClick = { showAddLoanDialog = true }) {
                    Icon(Icons.Filled.Add, contentDescription = "Add Loan")
                }
            }
        },
        containerColor = if (isSystemInDarkTheme()) {
            MaterialTheme.colorScheme.surfaceContainerLowest
        } else {
            MaterialTheme.colorScheme.background
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab])
                    )
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            when (selectedTab) {
                0 -> FinancialSummaryScreen(memberViewModel, savingsViewModel, loanViewModel)
                1 -> MembersTab(memberViewModel)
                2 -> SavingsTab(memberViewModel, savingsViewModel)
                else -> LoansTab(memberViewModel, loanViewModel)
            }
        }
    }

    if (showAddDialog) {
        AddMemberDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name, phone, photoUri ->
                memberViewModel.addMember(name, phone, photoUri)
                showAddDialog = false
            }
        )
    }

    if (showAddSavingsDialog) {
        AddSavingsDialog(
            members = memberViewModel.allMembers.collectAsState().value,
            onDismiss = { showAddSavingsDialog = false },
            onAdd = { memberId, amount, status ->
                savingsViewModel.addSavings(memberId, amount, System.currentTimeMillis(), status)
                showAddSavingsDialog = false
            }
        )
    }

    if (showAddLoanDialog) {
        AddLoanDialog(
            members = memberViewModel.allMembers.collectAsState().value,
            onDismiss = { showAddLoanDialog = false },
            onAdd = { memberId, principal, interestRate, timePeriod ->
                loanViewModel.addLoan(memberId, principal, interestRate, timePeriod)
                showAddLoanDialog = false
            }
        )
    }
}

@Composable
fun FinancialSummaryScreen(
    memberViewModel: MemberViewModel,
    savingsViewModel: SavingsViewModel,
    loanViewModel: LoanViewModel,
) {
    val context = LocalContext.current
    val clipboardManager = androidx.compose.ui.platform.LocalClipboardManager.current
    val members by memberViewModel.allMembers.collectAsState()
    val totalSavings by savingsViewModel.totalSavings.collectAsState()
    val totalOutstandingLoans by loanViewModel.totalOutstandingLoans.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    val memberSummaries = remember(members, totalSavings, totalOutstandingLoans) {
        members.map { member ->
            val savingsTotal = savingsViewModel.getTotalSavingsByMember(
                savingsViewModel.getSavingsByMember(member.id).value
            )
            val loansTotal = loanViewModel.getTotalOutstandingByMember(
                loanViewModel.getLoansByMember(member.id).value
            )
            MemberSummary(member.name, savingsTotal, loansTotal)
        }
    }
    val filteredSummaries = memberSummaries.filter {
        it.name.contains(searchQuery.trim(), ignoreCase = true)
    }
    val shareText = buildFinancialSummary(
        totalSavings = totalSavings,
        totalOutstandingLoans = totalOutstandingLoans,
        memberSummaries = filteredSummaries.map {
            "${it.name}: Savings ${formatAsCurrency(it.savings)}, Loans ${formatAsCurrency(it.loanOutstanding)}"
        }
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                text = context.getString(R.string.financial_summary),
                style = MaterialTheme.typography.headlineMedium
            )
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SummaryCard(context.getString(R.string.total_members), members.size.toString(), Modifier.weight(1f))
                SummaryCard(context.getString(R.string.active_members), filteredSummaries.size.toString(), Modifier.weight(1f))
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SummaryCard("Total Savings", formatAsCurrency(totalSavings), Modifier.weight(1f))
                SummaryCard("Outstanding Loans", formatAsCurrency(totalOutstandingLoans), Modifier.weight(1f))
            }
        }
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(context.getString(R.string.search_member)) },
                singleLine = true
            )
        }
        item {
            Text(
                text = context.getString(R.string.member_breakdown),
                style = MaterialTheme.typography.titleMedium
            )
        }
        if (filteredSummaries.isEmpty()) {
            item { Text(text = context.getString(R.string.no_members_found)) }
        } else {
            items(filteredSummaries) { summary ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = summary.name, style = MaterialTheme.typography.titleSmall)
                        Text(text = "Savings: ${formatAsCurrency(summary.savings)}")
                        Text(text = "Loans: ${formatAsCurrency(summary.loanOutstanding)}")
                    }
                }
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { shareViaWhatsApp(context, shareText) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(context.getString(R.string.share_on_whatsapp))
                }
                OutlinedButton(
                    onClick = { shareViaAnyApp(context, shareText) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(context.getString(R.string.share_summary))
                }
            }
        }
        item {
            TextButton(
                onClick = {
                    clipboardManager.setText(AnnotatedString(shareText))
                    Toast.makeText(context, context.getString(R.string.summary_copied), Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(context.getString(R.string.copy_summary))
            }
        }
    }
}

@Composable
fun SummaryCard(title: String, value: String, modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Composable
fun MemberCard(
    member: Member,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Person, contentDescription = null, modifier = Modifier.size(40.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(member.name, style = MaterialTheme.typography.titleMedium)
                    Text(member.phone, style = MaterialTheme.typography.bodyMedium)
                }
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Filled.Edit, contentDescription = "Edit Member")
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Filled.Delete, contentDescription = "Delete Member", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun MembersTab(memberViewModel: MemberViewModel) {
    val members by memberViewModel.allMembers.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var selectedMemberToEdit by remember { mutableStateOf<Member?>(null) }
    var memberToDelete by remember { mutableStateOf<Member?>(null) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    val filteredMembers = members.filter {
        it.name.contains(searchQuery.trim(), ignoreCase = true) || it.phone.contains(searchQuery.trim())
    }

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            label = { Text("Search Members") },
            singleLine = true
        )

        if (filteredMembers.isEmpty()) {
            BoxedMessage(message = if (members.isEmpty()) "No members added yet." else "No members found.")
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredMembers) { member ->
                    MemberCard(
                        member = member,
                        onEdit = {
                            selectedMemberToEdit = member
                            showEditDialog = true
                        },
                        onDelete = {
                            memberToDelete = member
                            showDeleteConfirm = true
                        }
                    )
                }
            }
        }
    }

    if (showEditDialog && selectedMemberToEdit != null) {
        EditMemberDialog(
            member = selectedMemberToEdit!!,
            onDismiss = { showEditDialog = false },
            onUpdate = { name, phone, photoUri ->
                memberViewModel.updateMember(selectedMemberToEdit!!.copy(name = name, phone = phone, photoUri = photoUri))
                showEditDialog = false
            }
        )
    }

    if (showDeleteConfirm && memberToDelete != null) {
        ConfirmDeleteDialog(
            title = "Delete Member",
            message = "Are you sure you want to delete ${memberToDelete!!.name}? This will also delete all associated savings and loans.",
            onConfirm = {
                memberViewModel.deleteMember(memberToDelete!!)
                showDeleteConfirm = false
                memberToDelete = null
            },
            onDismiss = {
                showDeleteConfirm = false
                memberToDelete = null
            }
        )
    }
}

@Composable
fun SavingsTab(memberViewModel: MemberViewModel, savingsViewModel: SavingsViewModel) {
    val members by memberViewModel.allMembers.collectAsState()
    val allSavings by savingsViewModel.allSavings.collectAsState()
    var selectedSavingsToEdit by remember { mutableStateOf<Savings?>(null) }
    var savingsToDelete by remember { mutableStateOf<Savings?>(null) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    if (allSavings.isEmpty()) {
        BoxedMessage(message = "No savings recorded yet.")
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(allSavings) { savings ->
            SavingsCard(
                savings = savings,
                memberName = members.firstOrNull { it.id == savings.memberId }?.name ?: "Unknown",
                onEdit = {
                    selectedSavingsToEdit = savings
                    showEditDialog = true
                },
                onDelete = {
                    savingsToDelete = savings
                    showDeleteConfirm = true
                }
            )
        }
    }

    if (showEditDialog && selectedSavingsToEdit != null) {
        EditSavingsDialog(
            savings = selectedSavingsToEdit!!,
            members = members,
            onDismiss = { showEditDialog = false },
            onUpdate = { memberId, amount, status ->
                savingsViewModel.updateSavings(selectedSavingsToEdit!!.copy(memberId = memberId, amount = amount, status = status))
                showEditDialog = false
            }
        )
    }

    if (showDeleteConfirm && savingsToDelete != null) {
        ConfirmDeleteDialog(
            title = "Delete Savings",
            message = "Are you sure you want to delete this savings record?",
            onConfirm = {
                savingsViewModel.deleteSavings(savingsToDelete!!)
                showDeleteConfirm = false
                savingsToDelete = null
            },
            onDismiss = {
                showDeleteConfirm = false
                savingsToDelete = null
            }
        )
    }
}

@Composable
fun SavingsCard(
    savings: Savings,
    memberName: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(memberName, style = MaterialTheme.typography.titleMedium)
                Row {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit Savings")
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete Savings", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Amount: ${formatAsCurrency(savings.amount)}")
            Text("Status: ${savings.status}")
            Text("Date: ${java.text.SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(java.util.Date(savings.date))}")
        }
    }
}

@Composable
fun LoansTab(memberViewModel: MemberViewModel, loanViewModel: LoanViewModel) {
    val members by memberViewModel.allMembers.collectAsState()
    val loans by loanViewModel.allLoans.collectAsState()
    var selectedLoanToEdit by remember { mutableStateOf<Loan?>(null) }
    var loanToDelete by remember { mutableStateOf<Loan?>(null) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    if (loans.isEmpty()) {
        BoxedMessage(message = "No loans recorded yet.")
        return
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(loans) { loan ->
            LoanCard(
                loan = loan,
                memberName = members.firstOrNull { it.id == loan.memberId }?.name ?: "Unknown",
                onEdit = {
                    selectedLoanToEdit = loan
                    showEditDialog = true
                },
                onDelete = {
                    loanToDelete = loan
                    showDeleteConfirm = true
                },
                onMarkAsPaid = { loanViewModel.markLoanAsPaid(loan) },
                loanViewModel = loanViewModel
            )
        }
    }

    if (showEditDialog && selectedLoanToEdit != null) {
        EditLoanDialog(
            loan = selectedLoanToEdit!!,
            members = members,
            onDismiss = { showEditDialog = false },
            onUpdate = { memberId, principal, interestRate, timePeriod ->
                loanViewModel.updateLoan(selectedLoanToEdit!!.copy(memberId = memberId, principal = principal, interestRate = interestRate, timePeriod = timePeriod))
                showEditDialog = false
            }
        )
    }

    if (showDeleteConfirm && loanToDelete != null) {
        ConfirmDeleteDialog(
            title = "Delete Loan",
            message = "Are you sure you want to delete this loan?",
            onConfirm = {
                loanViewModel.deleteLoan(loanToDelete!!)
                showDeleteConfirm = false
                loanToDelete = null
            },
            onDismiss = {
                showDeleteConfirm = false
                loanToDelete = null
            }
        )
    }
}

@Composable
private fun LoanCard(
    loan: Loan,
    memberName: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onMarkAsPaid: () -> Unit,
    loanViewModel: LoanViewModel
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(memberName, style = MaterialTheme.typography.titleMedium)
                Row {
                    IconButton(onClick = onEdit) {
                        Icon(Icons.Filled.Edit, contentDescription = "Edit Loan")
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete Loan", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Principal: ${formatAsCurrency(loan.principal)}")
            Text("Rate: ${loan.interestRate}%")
            Text("Months: ${loan.timePeriod}")
            Text("Total with Interest: ${formatAsCurrency(loanViewModel.calculateTotalWithInterest(loan))}")
            Text(
                if (loan.isPaid) "Status: Paid ✓" else "Status: Outstanding",
                color = if (loan.isPaid) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
            if (!loan.isPaid) {
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onMarkAsPaid,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Mark as Paid")
                }
            }
        }
    }
}

@Composable
private fun BoxedMessage(message: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(message, style = MaterialTheme.typography.bodyLarge)
    }
}

fun buildFinancialSummary(
    totalSavings: Double,
    totalOutstandingLoans: Double,
    memberSummaries: List<String>
): String {
    val builder = StringBuilder()
    builder.append("Financial Summary - Mahila Shakti Unnati\n\n")
    builder.append("Total Savings: ₹${totalSavings}\n")
    builder.append("Total Outstanding Loans: ₹${totalOutstandingLoans}\n\n")
    builder.append("Member Breakdown:\n")
    memberSummaries.forEach { summary ->
        builder.append("- $summary\n")
    }
    return builder.toString()
}

fun shareViaWhatsApp(context: android.content.Context, summary: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, summary)
        setPackage("com.whatsapp")
    }
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, context.getString(R.string.whatsapp_not_found), Toast.LENGTH_SHORT).show()
        shareViaAnyApp(context, summary)
    }
}

fun shareViaAnyApp(context: android.content.Context, summary: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, summary)
    }
    context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_summary)))
}

private data class MemberSummary(
    val name: String,
    val savings: Double,
    val loanOutstanding: Double
)

private fun formatAsCurrency(value: Double): String {
    return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("en-IN")).format(value)
}

@Composable
private fun AddMemberDialog(
    onDismiss: () -> Unit,
    onAdd: (String, String, String?) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var photoUri by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Member") },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = photoUri ?: "",
                    onValueChange = { photoUri = it.takeIf { it.isNotBlank() } },
                    label = { Text("Photo URI (optional)") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank() && phone.isNotBlank()) {
                        onAdd(name.trim(), phone.trim(), photoUri?.trim())
                    }
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun EditMemberDialog(
    member: Member,
    onDismiss: () -> Unit,
    onUpdate: (String, String, String?) -> Unit
) {
    var name by remember { mutableStateOf(member.name) }
    var phone by remember { mutableStateOf(member.phone) }
    var photoUri by remember { mutableStateOf(member.photoUri) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Member") },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = photoUri ?: "",
                    onValueChange = { photoUri = it.takeIf { it.isNotBlank() } },
                    label = { Text("Photo URI (optional)") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank() && phone.isNotBlank()) {
                        onUpdate(name.trim(), phone.trim(), photoUri?.trim())
                    }
                }
            ) {
                Text("Update")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddSavingsDialog(
    members: List<Member>,
    onDismiss: () -> Unit,
    onAdd: (Long, Double, String) -> Unit
) {
    var selectedMemberId by remember { mutableStateOf<Long?>(null) }
    var amount by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Paid") }
    var memberExpanded by remember { mutableStateOf(false) }
    var statusExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Savings") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                if (members.isNotEmpty()) {
                    ExposedDropdownMenuBox(
                        expanded = memberExpanded,
                        onExpandedChange = { memberExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = members.find { it.id == selectedMemberId }?.name ?: "Select Member",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Member") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = memberExpanded,
                            onDismissRequest = { memberExpanded = false }
                        ) {
                            members.forEach { member ->
                                DropdownMenuItem(
                                    text = { Text(member.name) },
                                    onClick = {
                                        selectedMemberId = member.id
                                        memberExpanded = false
                                    }
                                )
                            }
                        }
                    }
                } else {
                    Text("No members available. Add members first.")
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                ExposedDropdownMenuBox(
                    expanded = statusExpanded,
                    onExpandedChange = { statusExpanded = it }
                ) {
                    OutlinedTextField(
                        value = status,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Status") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = statusExpanded,
                        onDismissRequest = { statusExpanded = false }
                    ) {
                        listOf("Paid", "Pending").forEach { s ->
                            DropdownMenuItem(
                                text = { Text(s) },
                                onClick = {
                                    status = s
                                    statusExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (selectedMemberId != null && amount.isNotBlank()) {
                        onAdd(selectedMemberId!!, amount.toDoubleOrNull() ?: 0.0, status)
                    }
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditSavingsDialog(
    savings: Savings,
    members: List<Member>,
    onDismiss: () -> Unit,
    onUpdate: (Long, Double, String) -> Unit
) {
    var selectedMemberId by remember { mutableStateOf(savings.memberId) }
    var amount by remember { mutableStateOf(savings.amount.toString()) }
    var status by remember { mutableStateOf(savings.status) }
    var memberExpanded by remember { mutableStateOf(false) }
    var statusExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Savings") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                ExposedDropdownMenuBox(
                    expanded = memberExpanded,
                    onExpandedChange = { memberExpanded = it }
                ) {
                    OutlinedTextField(
                        value = members.find { it.id == selectedMemberId }?.name ?: "Select Member",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Member") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = memberExpanded,
                        onDismissRequest = { memberExpanded = false }
                    ) {
                        members.forEach { member ->
                            DropdownMenuItem(
                                text = { Text(member.name) },
                                onClick = {
                                    selectedMemberId = member.id
                                    memberExpanded = false
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                ExposedDropdownMenuBox(
                    expanded = statusExpanded,
                    onExpandedChange = { statusExpanded = it }
                ) {
                    OutlinedTextField(
                        value = status,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Status") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = statusExpanded,
                        onDismissRequest = { statusExpanded = false }
                    ) {
                        listOf("Paid", "Pending").forEach { s ->
                            DropdownMenuItem(
                                text = { Text(s) },
                                onClick = {
                                    status = s
                                    statusExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (amount.isNotBlank()) {
                        onUpdate(selectedMemberId, amount.toDoubleOrNull() ?: 0.0, status)
                    }
                }
            ) {
                Text("Update")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddLoanDialog(
    members: List<Member>,
    onDismiss: () -> Unit,
    onAdd: (Long, Double, Double, Int) -> Unit
) {
    var selectedMemberId by remember { mutableStateOf<Long?>(null) }
    var principal by remember { mutableStateOf("") }
    var interestRate by remember { mutableStateOf("") }
    var timePeriod by remember { mutableStateOf("") }
    var memberExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Loan") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                if (members.isNotEmpty()) {
                    ExposedDropdownMenuBox(
                        expanded = memberExpanded,
                        onExpandedChange = { memberExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = members.find { it.id == selectedMemberId }?.name ?: "Select Member",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Member") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = memberExpanded,
                            onDismissRequest = { memberExpanded = false }
                        ) {
                            members.forEach { member ->
                                DropdownMenuItem(
                                    text = { Text(member.name) },
                                    onClick = {
                                        selectedMemberId = member.id
                                        memberExpanded = false
                                    }
                                )
                            }
                        }
                    }
                } else {
                    Text("No members available. Add members first.")
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = principal,
                    onValueChange = { principal = it },
                    label = { Text("Principal Amount") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = interestRate,
                    onValueChange = { interestRate = it },
                    label = { Text("Interest Rate (%)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = timePeriod,
                    onValueChange = { timePeriod = it },
                    label = { Text("Time Period (months)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (selectedMemberId != null && principal.isNotBlank() && interestRate.isNotBlank() && timePeriod.isNotBlank()) {
                        onAdd(
                            selectedMemberId!!,
                            principal.toDoubleOrNull() ?: 0.0,
                            interestRate.toDoubleOrNull() ?: 0.0,
                            timePeriod.toIntOrNull() ?: 0
                        )
                    }
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditLoanDialog(
    loan: Loan,
    members: List<Member>,
    onDismiss: () -> Unit,
    onUpdate: (Long, Double, Double, Int) -> Unit
) {
    var selectedMemberId by remember { mutableStateOf(loan.memberId) }
    var principal by remember { mutableStateOf(loan.principal.toString()) }
    var interestRate by remember { mutableStateOf(loan.interestRate.toString()) }
    var timePeriod by remember { mutableStateOf(loan.timePeriod.toString()) }
    var memberExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Loan") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                ExposedDropdownMenuBox(
                    expanded = memberExpanded,
                    onExpandedChange = { memberExpanded = it }
                ) {
                    OutlinedTextField(
                        value = members.find { it.id == selectedMemberId }?.name ?: "Select Member",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Member") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = memberExpanded,
                        onDismissRequest = { memberExpanded = false }
                    ) {
                        members.forEach { member ->
                            DropdownMenuItem(
                                text = { Text(member.name) },
                                onClick = {
                                    selectedMemberId = member.id
                                    memberExpanded = false
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = principal,
                    onValueChange = { principal = it },
                    label = { Text("Principal Amount") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = interestRate,
                    onValueChange = { interestRate = it },
                    label = { Text("Interest Rate (%)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = timePeriod,
                    onValueChange = { timePeriod = it },
                    label = { Text("Time Period (months)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (principal.isNotBlank() && interestRate.isNotBlank() && timePeriod.isNotBlank()) {
                        onUpdate(
                            selectedMemberId,
                            principal.toDoubleOrNull() ?: 0.0,
                            interestRate.toDoubleOrNull() ?: 0.0,
                            timePeriod.toIntOrNull() ?: 0
                        )
                    }
                }
            ) {
                Text("Update")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun ConfirmDeleteDialog(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Delete")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}


