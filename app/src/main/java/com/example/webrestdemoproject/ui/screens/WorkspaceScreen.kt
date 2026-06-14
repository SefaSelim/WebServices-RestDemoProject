package com.example.webrestdemoproject.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.webrestdemoproject.data.DemoCategory
import com.example.webrestdemoproject.data.DemoContent
import com.example.webrestdemoproject.data.DemoTopic
import com.example.webrestdemoproject.ui.components.AlternativesCard
import com.example.webrestdemoproject.ui.components.BestPracticesCard
import com.example.webrestdemoproject.ui.components.ComparisonCard
import com.example.webrestdemoproject.ui.components.ConstraintsCard
import com.example.webrestdemoproject.ui.components.DemoCard
import com.example.webrestdemoproject.ui.components.MethodTableCard
import com.example.webrestdemoproject.ui.components.RestConsoleCard
import com.example.webrestdemoproject.ui.components.SearchField
import com.example.webrestdemoproject.ui.components.SectionHeader
import com.example.webrestdemoproject.ui.components.SecurityCard
import com.example.webrestdemoproject.ui.components.StatusCodesCard
import com.example.webrestdemoproject.ui.components.TopSection
import com.example.webrestdemoproject.ui.components.TopicCard
import com.example.webrestdemoproject.ui.components.TopicDetailCard
import com.example.webrestdemoproject.viewmodel.MainViewModel
import com.example.webrestdemoproject.viewmodel.RestDemoUiState

@Composable
fun WorkspaceScreen(viewModel: MainViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    val visibleTopics = filteredTopics(uiState)
    val selectedTopic = visibleTopics.firstOrNull { it.id == uiState.selectedTopicId }
        ?: visibleTopics.firstOrNull()
        ?: uiState.topics.first()

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFF5E6D3),
            Color(0xFFD1D9FF),
            Color(0xFFF8FFF0)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = backgroundBrush)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            item {
                TopSection(
                    title = "Web Service REST Demo",
                    subtitle = "Presentation content and a working mock REST flow for the Mobile Programming course",
                    onBackClick = viewModel::onBackClick,
                    onAddClick = viewModel::onAddTaskClick
                )
            }

            item {
                ActionMessage(uiState.actionMessage, uiState.isLoading)
            }

            item {
                SectionHeader(
                    title = "Presentation Pages",
                    subtitle = "Search and category filters work across all slide content.",
                    onSearchClick = viewModel::onSearchClick,
                    onFilterClick = viewModel::onFilterClick,
                    filterLabel = uiState.categoryFilter.label
                )
            }

            if (uiState.isSearchVisible) {
                item {
                    SearchField(
                        value = uiState.searchQuery,
                        onValueChange = viewModel::onSearchQueryChange
                    )
                }
            }

            item {
                CategoryStrip(
                    selected = uiState.categoryFilter,
                    onSelect = viewModel::onCategorySelected
                )
            }

            if (visibleTopics.isEmpty()) {
                item {
                    EmptySearchCard()
                }
            } else {
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(vertical = 8.dp)
                    ) {
                        items(visibleTopics, key = { it.id }) { topic ->
                            TopicCard(
                                topic = topic,
                                selected = topic.id == selectedTopic.id,
                                onClick = { viewModel.onSelectTopic(topic.id) }
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                TopicDetailCard(topic = selectedTopic)
            }

            selectedTopicCards(
                topic = selectedTopic,
                uiState = uiState,
                viewModel = viewModel
            )

            item {
                RestConsoleCard(
                    leads = uiState.leads,
                    tasks = uiState.tasks,
                    logs = uiState.logs,
                    isLoading = uiState.isLoading,
                    onGetLeads = viewModel::onGetLeadsClick,
                    onRunMethod = viewModel::onRunMethod,
                    onDeleteLead = viewModel::onDeleteLead,
                    onNotifyTask = viewModel::onNotifyTask,
                    onClearLogs = viewModel::onClearLogs,
                    onResetDemo = viewModel::onResetDemo
                )
            }
        }
    }
}

private fun androidx.compose.foundation.lazy.LazyListScope.selectedTopicCards(
    topic: DemoTopic,
    uiState: RestDemoUiState,
    viewModel: MainViewModel
) {
    when (topic.id) {
        "soap-rest" -> item { ComparisonCard(DemoContent.comparisonRows) }
        "constraints" -> item { ConstraintsCard(DemoContent.constraints) }
        "anatomy" -> item {
            MethodTableCard(
                methods = DemoContent.methodExamples,
                selectedFilter = uiState.methodFilter,
                onFilterClick = viewModel::onMethodFilterClick,
                onRunMethod = viewModel::onRunMethod
            )
        }
        "status-codes" -> item {
            StatusCodesCard(
                groups = DemoContent.statusGroups,
                onRunMethod = viewModel::onRunMethod
            )
        }
        "best-practices" -> item { BestPracticesCard(DemoContent.bestPractices) }
        "security" -> item {
            SecurityCard(
                items = DemoContent.securityItems,
                pitfalls = DemoContent.securityPitfalls,
                jwtToken = uiState.jwtToken,
                onGenerateJwt = viewModel::onGenerateJwtClick
            )
        }
        "alternatives" -> item { AlternativesCard(DemoContent.alternatives) }
    }
}

@Composable
private fun ActionMessage(message: String?, isLoading: Boolean) {
    if (message == null && !isLoading) return

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp),
        shape = RoundedCornerShape(18.dp),
        color = Color.Black.copy(alpha = 0.78f)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.padding(end = 12.dp),
                    color = Color(0xFFCCFF00),
                    strokeWidth = 2.dp
                )
            }
            Text(
                text = message ?: "Request running...",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
        }
    }
}

@Composable
private fun CategoryStrip(
    selected: DemoCategory,
    onSelect: (DemoCategory) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        DemoCategory.entries.forEach { category ->
            Surface(
                onClick = { onSelect(category) },
                shape = RoundedCornerShape(999.dp),
                color = if (selected == category) Color.Black else Color.White.copy(alpha = 0.88f)
            ) {
                Text(
                    text = category.label,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (selected == category) Color.White else Color.Black
                )
            }
        }
    }
}

@Composable
private fun EmptySearchCard() {
    DemoCard {
        Text(
            text = "No presentation page matched the search/filter.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF333333)
        )
    }
}

private fun filteredTopics(state: RestDemoUiState): List<DemoTopic> {
    val query = state.searchQuery.trim().lowercase()
    return state.topics
        .filter { state.categoryFilter == DemoCategory.ALL || it.category == state.categoryFilter }
        .filter { topic ->
            query.isBlank() ||
                topic.title.lowercase().contains(query) ||
                topic.subtitle.lowercase().contains(query) ||
                topic.tags.any { it.lowercase().contains(query) } ||
                topic.sections.any { section ->
                    section.title.lowercase().contains(query) ||
                        section.body.orEmpty().lowercase().contains(query) ||
                        section.bullets.any { bullet -> bullet.lowercase().contains(query) } ||
                        section.codeLines.any { code -> code.lowercase().contains(query) }
                }
        }
}
