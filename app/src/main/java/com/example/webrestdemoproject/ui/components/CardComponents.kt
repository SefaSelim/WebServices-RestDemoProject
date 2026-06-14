package com.example.webrestdemoproject.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.webrestdemoproject.data.ApiLogEntry
import com.example.webrestdemoproject.data.AlternativeInfo
import com.example.webrestdemoproject.data.BestPracticeInfo
import com.example.webrestdemoproject.data.ComparisonRow
import com.example.webrestdemoproject.data.ConstraintInfo
import com.example.webrestdemoproject.data.DemoContent
import com.example.webrestdemoproject.data.DemoTopic
import com.example.webrestdemoproject.data.HttpMethodInfo
import com.example.webrestdemoproject.data.JwtTokenDetails
import com.example.webrestdemoproject.data.Lead
import com.example.webrestdemoproject.data.SecurityInfo
import com.example.webrestdemoproject.data.StatusCodeGroup
import com.example.webrestdemoproject.data.Task

@Composable
fun TopicCard(
    topic: DemoTopic,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .width(230.dp)
            .height(132.dp),
        shape = RoundedCornerShape(24.dp),
        color = if (selected) Color.Black else Color.White
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (selected) Color.White else Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = topic.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (selected) Color.White.copy(alpha = 0.78f) else Color(0xFF555555),
                    maxLines = 2
                )
            }
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                topic.slideNumbers.forEach {
                    MiniBadge(
                        label = "Slide $it",
                        dark = selected
                    )
                }
            }
        }
    }
}

@Composable
fun TopicDetailCard(topic: DemoTopic) {
    DemoCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )
                Text(
                    text = topic.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF4D4D4D)
                )
            }
            MiniBadge(label = topic.category.label, dark = false)
        }

        Spacer(modifier = Modifier.height(14.dp))
        TagRow(topic.tags)

        topic.sections.forEach { section ->
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = section.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.Black
            )
            section.body?.let {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF333333)
                )
            }
            section.bullets.forEach { bullet ->
                BulletLine(text = bullet)
            }
            if (section.codeLines.isNotEmpty()) {
                CodeBlock(lines = section.codeLines)
            }
        }
    }
}

@Composable
fun ComparisonCard(rows: List<ComparisonRow>) {
    DemoCard(title = "SOAP vs REST Comparison") {
        rows.forEachIndexed { index, row ->
            if (index > 0) HorizontalDivider(color = Color.Black.copy(alpha = 0.08f))
            Column(modifier = Modifier.padding(vertical = 10.dp)) {
                Text(row.title, fontWeight = FontWeight.Bold, color = Color.Black)
                Spacer(modifier = Modifier.height(6.dp))
                TwoColumnText(leftTitle = "SOAP", left = row.soap, rightTitle = "REST", right = row.rest)
            }
        }
    }
}

@Composable
fun ConstraintsCard(items: List<ConstraintInfo>) {
    DemoCard(title = "6 REST Architectural Constraints") {
        items.forEach { item ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                shape = RoundedCornerShape(18.dp),
                color = if (item.isOptional) Color(0xFFEAF0FF) else Color(0xFFF7F7F7)
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                    NumberCircle(number = item.order.toString())
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(item.title, fontWeight = FontWeight.Bold, color = Color.Black)
                            if (item.isOptional) {
                                Spacer(modifier = Modifier.width(8.dp))
                                MiniBadge(label = "Optional", dark = false)
                            }
                        }
                        Text(item.detail, style = MaterialTheme.typography.bodySmall, color = Color(0xFF444444))
                    }
                }
            }
        }
    }
}

@Composable
fun MethodTableCard(
    methods: List<HttpMethodInfo>,
    selectedFilter: String,
    onFilterClick: (String) -> Unit,
    onRunMethod: (String) -> Unit
) {
    val visibleMethods = if (selectedFilter == "ALL") methods else methods.filter { it.method == selectedFilter }

    DemoCard(title = "HTTP Methods and Live Endpoints") {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("ALL", "GET", "POST", "PUT", "PATCH", "DELETE").forEach { method ->
                Surface(
                    onClick = { onFilterClick(method) },
                    shape = RoundedCornerShape(999.dp),
                    color = if (selectedFilter == method) Color.Black else Color.Black.copy(alpha = 0.08f)
                ) {
                    Text(
                        text = method,
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp),
                        color = if (selectedFilter == method) Color.White else Color.Black,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))
        visibleMethods.forEach { method ->
            MethodRow(method = method, onRunMethod = onRunMethod)
        }
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFFFFF7D6),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(
                text = "Note: The presentation table shows PATCH as idempotent. In real APIs, PATCH idempotency can depend on endpoint design.",
                modifier = Modifier.padding(12.dp),
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF4D3A00)
            )
        }
    }
}

@Composable
fun StatusCodesCard(groups: List<StatusCodeGroup>, onRunMethod: (String) -> Unit) {
    DemoCard(title = "HTTP Status Codes") {
        groups.forEach { group ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(18.dp),
                color = statusColor(group.family)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "${group.family} - ${group.title}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.Black
                    )
                    group.items.forEach { item ->
                        Row(modifier = Modifier.padding(top = 8.dp), verticalAlignment = Alignment.Top) {
                            Text(
                                text = item.code,
                                modifier = Modifier.width(46.dp),
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                            Column {
                                Text(item.title, fontWeight = FontWeight.Bold, color = Color.Black)
                                Text(item.detail, style = MaterialTheme.typography.bodySmall, color = Color(0xFF333333))
                            }
                        }
                    }
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ActionButton(
                label = "Try 404",
                icon = Icons.Default.PlayArrow,
                onClick = { onRunMethod("404") },
                containerColor = Color(0xFFB3261E)
            )
            ActionButton(
                label = "Try 429",
                icon = Icons.Default.PlayArrow,
                onClick = { onRunMethod("429") },
                containerColor = Color(0xFF7A4D00)
            )
        }
        BulletLine(text = "Never return 200 OK for an error.")
    }
}

@Composable
fun BestPracticesCard(items: List<BestPracticeInfo>) {
    DemoCard(title = "REST API Best Practices") {
        items.forEach { item ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFFF7F7F7)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(item.title, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text(item.detail, style = MaterialTheme.typography.bodySmall, color = Color(0xFF444444))
                    Spacer(modifier = Modifier.height(6.dp))
                    CodeBlock(lines = listOf(item.example))
                }
            }
        }
    }
}

@Composable
fun SecurityCard(
    items: List<SecurityInfo>,
    pitfalls: List<SecurityInfo>,
    jwtToken: JwtTokenDetails,
    onGenerateJwt: () -> Unit
) {
    DemoCard(title = "REST API Security") {
        Text(
            text = "Authentication options",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.Black
        )
        items.forEach { item ->
            BulletLine(text = "${item.title}: ${item.detail}")
        }
        Spacer(modifier = Modifier.height(14.dp))
        JwtTokenPanel(
            jwtToken = jwtToken,
            onGenerateJwt = onGenerateJwt
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Common Security Pitfalls",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.Black
        )
        pitfalls.forEach { item ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFFFEDEA)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(item.title, fontWeight = FontWeight.Bold, color = Color(0xFF7A271A))
                    Text(item.detail, style = MaterialTheme.typography.bodySmall, color = Color(0xFF4B1C15))
                }
            }
        }
    }
}

@Composable
private fun JwtTokenPanel(
    jwtToken: JwtTokenDetails,
    onGenerateJwt: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFFEAF8EA)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Real demo JWT", fontWeight = FontWeight.Bold, color = Color.Black)
                    Text(
                        "Signed with HS256 and sent inside the Authorization header.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF244226)
                    )
                }
                ActionButton(
                    label = "Generate",
                    icon = Icons.Default.Refresh,
                    onClick = onGenerateJwt,
                    containerColor = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            CodeBlock(lines = listOf("Header", jwtToken.headerJson, "Payload", jwtToken.payloadJson))
            CodeBlock(lines = listOf("Authorization: Bearer", jwtToken.token))
            Text(
                text = "iat=${jwtToken.issuedAtEpochSeconds}  exp=${jwtToken.expiresAtEpochSeconds}",
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                color = Color(0xFF244226)
            )
        }
    }
}

@Composable
fun AlternativesCard(items: List<AlternativeInfo>) {
    DemoCard(title = "Modern Alternatives to REST") {
        items.forEach { item ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFFF2F7FF)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("${item.name} - ${item.origin}", fontWeight = FontWeight.Bold, color = Color.Black)
                    Text(item.description, style = MaterialTheme.typography.bodySmall, color = Color(0xFF333333))
                    item.features.forEach { feature -> BulletLine(text = feature) }
                    MiniBadge(label = "Best fit: ${item.bestFit}", dark = false)
                }
            }
        }
        TwoColumnText(
            leftTitle = "Public web/mobile",
            left = "REST",
            rightTitle = "Internal microservices",
            right = "gRPC"
        )
    }
}

@Composable
fun RestConsoleCard(
    leads: List<Lead>,
    tasks: List<Task>,
    logs: List<ApiLogEntry>,
    isLoading: Boolean,
    onGetLeads: () -> Unit,
    onRunMethod: (String) -> Unit,
    onDeleteLead: (String) -> Unit,
    onNotifyTask: (String) -> Unit,
    onClearLogs: () -> Unit,
    onResetDemo: () -> Unit
) {
    DemoCard(title = "Live REST Simulation") {
        Text(
            text = "Buttons change real state in the mock repository and produce a response log below.",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF444444)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ActionButton("GET", Icons.Default.PlayArrow, onGetLeads)
            ActionButton("POST", Icons.Default.PlayArrow, { onRunMethod("POST") }, containerColor = Color(0xFF245B2D))
            ActionButton("PUT", Icons.Default.PlayArrow, { onRunMethod("PUT") }, containerColor = Color(0xFF254F82))
            ActionButton("PATCH", Icons.Default.PlayArrow, { onRunMethod("PATCH") }, containerColor = Color(0xFF5D3A9B))
            ActionButton("DELETE", Icons.Default.Delete, { onRunMethod("DELETE") }, containerColor = Color(0xFF8C1D18))
            ActionButton("Reset", Icons.Default.Refresh, onResetDemo, containerColor = Color.White, contentColor = Color.Black)
        }

        if (isLoading) {
            Spacer(modifier = Modifier.height(12.dp))
            Text("Request running...", style = MaterialTheme.typography.bodySmall, color = Color(0xFF555555))
        }

        Spacer(modifier = Modifier.height(18.dp))
        Text("Lead resources", fontWeight = FontWeight.Bold, color = Color.Black)
        if (leads.isEmpty()) {
            EmptyState(text = "The lead list is empty. Use Reset to restore the demo data.")
        } else {
            leads.forEach { lead ->
                LeadCard(lead = lead, onDelete = onDeleteLead)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("Task resources", fontWeight = FontWeight.Bold, color = Color.Black)
        tasks.forEach { task ->
            TaskCard(task = task, onNotify = onNotifyTask)
        }

        Spacer(modifier = Modifier.height(14.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Response log", fontWeight = FontWeight.Bold, color = Color.Black)
            Surface(onClick = onClearLogs, shape = RoundedCornerShape(999.dp), color = Color.Black.copy(alpha = 0.08f)) {
                Text(
                    text = "Clear",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )
            }
        }
        if (logs.isEmpty()) {
            EmptyState(text = "No response yet.")
        } else {
            logs.forEach { log -> ApiLogCard(log) }
        }
    }
}

@Composable
fun LeadCard(lead: Lead, onDelete: (String) -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        tonalElevation = 1.dp
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            InitialAvatar(text = lead.name)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(lead.name, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(lead.role, style = MaterialTheme.typography.bodySmall, color = Color(0xFF555555))
                Text(
                    text = "${lead.project} - status=${lead.status} - createdAt=${lead.createdAt}",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF666666)
                )
                TagRow(tags = lead.tags)
            }
            CircularIconButton(
                icon = Icons.Default.Delete,
                onClick = { onDelete(lead.id) },
                size = 38.dp,
                containerColor = Color(0xFFFFEDEA),
                contentColor = Color(0xFF8C1D18),
                contentDescription = "Delete lead"
            )
        }
    }
}

@Composable
fun TaskCard(task: Task, onNotify: (String) -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        shape = RoundedCornerShape(18.dp),
        color = Color(0xFFCCFF00)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                InitialAvatar(text = task.assignedTo, background = Color.Black, content = Color.White)
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(task.title, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text("${task.assignedTo} - ${task.role}", style = MaterialTheme.typography.bodySmall, color = Color.Black)
                }
                CircularIconButton(
                    icon = Icons.Default.Notifications,
                    onClick = { onNotify(task.id) },
                    size = 38.dp,
                    containerColor = Color.White,
                    contentDescription = "Update status with PATCH"
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Surface(shape = RoundedCornerShape(14.dp), color = Color.Black.copy(alpha = 0.07f)) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "${task.duration} - ${task.dateTime} - status=${task.status}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Black
                    )
                    Text(
                        text = "participants=${task.participants.joinToString()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF333333)
                    )
                }
            }
        }
    }
}

@Composable
fun ApiLogCard(log: ApiLogEntry) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF101010)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                MiniBadge(label = "#${log.id}", dark = true)
                Spacer(modifier = Modifier.width(8.dp))
                Text("${log.method} ${log.endpoint}", fontWeight = FontWeight.Bold, color = Color.White)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(log.status, color = Color(0xFFCCFF00), fontWeight = FontWeight.Bold)
            Text(log.note, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.78f))
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = log.response,
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                color = Color.White.copy(alpha = 0.72f)
            )
        }
    }
}

@Composable
fun DemoCard(
    modifier: Modifier = Modifier,
    title: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.92f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            if (title != null) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            content()
        }
    }
}

@Composable
private fun MethodRow(method: HttpMethodInfo, onRunMethod: (String) -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                MethodBadge(method.method)
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(method.action, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text("Idempotent: ${method.idempotent}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF555555))
                }
                ActionButton(
                    label = "Try",
                    icon = Icons.Default.PlayArrow,
                    onClick = { onRunMethod(method.method) },
                    containerColor = Color.Black
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            CodeBlock(lines = listOf(method.example, method.demoEndpoint))
            Text(method.note, style = MaterialTheme.typography.bodySmall, color = Color(0xFF444444))
        }
    }
}

@Composable
private fun TwoColumnText(
    leftTitle: String,
    left: String,
    rightTitle: String,
    right: String
) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Column(
            modifier = Modifier
                .weight(1f)
                .background(Color(0xFFF5F5F5), RoundedCornerShape(14.dp))
                .padding(12.dp)
        ) {
            Text(leftTitle, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(left, style = MaterialTheme.typography.bodySmall, color = Color(0xFF444444))
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .background(Color(0xFFEAF8EA), RoundedCornerShape(14.dp))
                .padding(12.dp)
        ) {
            Text(rightTitle, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(right, style = MaterialTheme.typography.bodySmall, color = Color(0xFF244226))
        }
    }
}

@Composable
private fun TagRow(tags: List<String>) {
    Row(
        modifier = Modifier
            .padding(top = 8.dp)
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        tags.forEach { tag ->
            MiniBadge(label = tag, dark = false)
        }
    }
}

@Composable
private fun BulletLine(text: String) {
    Row(modifier = Modifier.padding(top = 8.dp), verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .padding(top = 7.dp)
                .size(6.dp)
                .clip(CircleShape)
                .background(Color.Black)
        )
        Spacer(modifier = Modifier.width(9.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF333333))
    }
}

@Composable
private fun CodeBlock(lines: List<String>) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp, bottom = 8.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF111111)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            lines.forEach { line ->
                Text(
                    text = line,
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                    color = Color(0xFFCCFF00)
                )
            }
        }
    }
}

@Composable
private fun MiniBadge(label: String, dark: Boolean) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = if (dark) Color.White.copy(alpha = 0.16f) else Color.Black.copy(alpha = 0.08f)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = if (dark) Color.White else Color.Black
        )
    }
}

@Composable
private fun MethodBadge(method: String) {
    val color = when (method) {
        "GET" -> Color(0xFFEAF8EA)
        "POST" -> Color(0xFFEAF0FF)
        "PUT" -> Color(0xFFFFF2CC)
        "PATCH" -> Color(0xFFF1E8FF)
        "DELETE" -> Color(0xFFFFEDEA)
        else -> Color(0xFFF2F2F2)
    }
    Surface(shape = RoundedCornerShape(12.dp), color = color) {
        Text(
            text = method,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

@Composable
private fun NumberCircle(number: String) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Text(number, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun InitialAvatar(
    text: String,
    background: Color = Color(0xFFEAF0FF),
    content: Color = Color.Black
) {
    val initials = text
        .split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .joinToString("") { it.first().uppercaseChar().toString() }
        .ifBlank { "?" }
    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(CircleShape)
            .background(background)
            .border(1.dp, Color.White, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(initials, color = content, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun EmptyState(text: String) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.Black.copy(alpha = 0.06f)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(12.dp),
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF444444)
        )
    }
}

private fun statusColor(family: String): Color {
    return when (family) {
        "2xx" -> Color(0xFFEAF8EA)
        "3xx" -> Color(0xFFEAF0FF)
        "4xx" -> Color(0xFFFFF2CC)
        "5xx" -> Color(0xFFFFEDEA)
        else -> Color(0xFFF7F7F7)
    }
}
