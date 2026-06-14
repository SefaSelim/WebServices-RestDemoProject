package com.example.webrestdemoproject.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.webrestdemoproject.data.ApiLogEntry
import com.example.webrestdemoproject.data.DemoCategory
import com.example.webrestdemoproject.data.DemoContent
import com.example.webrestdemoproject.data.DemoJwtProvider
import com.example.webrestdemoproject.data.DemoResult
import com.example.webrestdemoproject.data.DemoTopic
import com.example.webrestdemoproject.data.JwtTokenDetails
import com.example.webrestdemoproject.data.Lead
import com.example.webrestdemoproject.data.MockRepository
import com.example.webrestdemoproject.data.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private var repository = MockRepository()

    private val _uiState = MutableStateFlow(RestDemoUiState())
    val uiState: StateFlow<RestDemoUiState> = _uiState

    private var nextLogId = 1

    init {
        refreshDemoData(addLog = true)
    }

    fun onSelectTopic(topicId: String) {
        _uiState.update {
            it.copy(
                selectedTopicId = topicId,
                actionMessage = "Page opened: ${topicTitle(topicId)}"
            )
        }
    }

    fun onBackClick() {
        val state = _uiState.value
        val topics = filteredTopics(state)
        val selectedIndex = topics.indexOfFirst { it.id == state.selectedTopicId }
        val previous = when {
            topics.isEmpty() -> DemoContent.topics.first()
            selectedIndex <= 0 -> topics.first()
            else -> topics[selectedIndex - 1]
        }
        _uiState.update {
            it.copy(
                selectedTopicId = previous.id,
                actionMessage = "Previous page: ${previous.title}"
            )
        }
    }

    fun onAddTaskClick() {
        viewModelScope.launch {
            setLoading(true)
            val result = repository.createTask()
            val tasks = repository.getTasks()
            val leads = repository.getLeads(search = _uiState.value.searchQuery)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    selectedTopicId = "anatomy",
                    leads = leads.body?.data.orEmpty(),
                    tasks = tasks.body?.data.orEmpty(),
                    actionMessage = "POST /v1/tasks completed: ${result.statusCode} ${result.statusText}",
                    logs = addLog(it.logs, result)
                )
            }
        }
    }

    fun onSearchClick() {
        _uiState.update {
            it.copy(
                isSearchVisible = !it.isSearchVisible,
                searchQuery = if (it.isSearchVisible) "" else it.searchQuery,
                actionMessage = if (it.isSearchVisible) "Search closed." else "Search opened."
            )
        }
        if (!_uiState.value.isSearchVisible) {
            refreshDemoData(addLog = false)
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        refreshDemoData(addLog = false)
    }

    fun onFilterClick() {
        val categories = DemoCategory.entries
        val current = _uiState.value.categoryFilter
        val next = categories[(categories.indexOf(current) + 1) % categories.size]
        onCategorySelected(next)
    }

    fun onCategorySelected(next: DemoCategory) {
        val nextTopics = DemoContent.topics.filter { next == DemoCategory.ALL || it.category == next }
        _uiState.update {
            it.copy(
                categoryFilter = next,
                selectedTopicId = nextTopics.firstOrNull()?.id ?: it.selectedTopicId,
                actionMessage = "Filter: ${next.label}"
            )
        }
    }

    fun onMethodFilterClick(method: String) {
        _uiState.update {
            it.copy(
                methodFilter = method,
                selectedTopicId = "anatomy",
                actionMessage = "HTTP metot filtresi: $method"
            )
        }
    }

    fun onGetLeadsClick() {
        viewModelScope.launch {
            setLoading(true)
            val result = repository.getLeads(search = _uiState.value.searchQuery)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    selectedTopicId = "anatomy",
                    leads = result.body?.data.orEmpty(),
                    actionMessage = "GET /v1/leads completed: ${result.statusCode} ${result.statusText}",
                    logs = addLog(it.logs, result)
                )
            }
        }
    }

    fun onDeleteLead(id: String) {
        viewModelScope.launch {
            setLoading(true)
            val result = repository.deleteLead(id)
            val leads = repository.getLeads(search = _uiState.value.searchQuery)
            _uiState.update {
                it.copy(
                    isLoading = false,
                    selectedTopicId = "status-codes",
                    leads = leads.body?.data.orEmpty(),
                    actionMessage = "DELETE /v1/leads/$id completed: ${result.statusCode} ${result.statusText}",
                    logs = addLog(it.logs, result)
                )
            }
        }
    }

    fun onNotifyTask(id: String) {
        viewModelScope.launch {
            setLoading(true)
            val result = repository.updateTaskStatus(id)
            val tasks = repository.getTasks()
            _uiState.update {
                it.copy(
                    isLoading = false,
                    selectedTopicId = "anatomy",
                    tasks = tasks.body?.data.orEmpty(),
                    actionMessage = "PATCH /v1/tasks/$id completed: ${result.statusCode} ${result.statusText}",
                    logs = addLog(it.logs, result)
                )
            }
        }
    }

    fun onRunMethod(method: String) {
        viewModelScope.launch {
            setLoading(true)
            val currentTaskId = _uiState.value.tasks.firstOrNull()?.id ?: "101"
            val currentLeadId = _uiState.value.leads.firstOrNull()?.id ?: "999"
            val result = when (method) {
                "GET" -> repository.getLeads(search = _uiState.value.searchQuery)
                "POST" -> repository.createTask()
                "PUT" -> repository.replaceTask(currentTaskId)
                "PATCH" -> repository.updateTaskStatus(currentTaskId)
                "DELETE" -> repository.deleteLead(currentLeadId)
                "404" -> repository.getMissingLead()
                "429" -> repository.triggerRateLimit()
                else -> repository.getLeads(search = _uiState.value.searchQuery)
            }
            val leads = repository.getLeads(search = _uiState.value.searchQuery)
            val tasks = repository.getTasks()
            _uiState.update {
                it.copy(
                    isLoading = false,
                    selectedTopicId = if (method == "404" || method == "429") "status-codes" else "anatomy",
                    leads = leads.body?.data.orEmpty(),
                    tasks = tasks.body?.data.orEmpty(),
                    actionMessage = "${result.method} ${result.endpoint} -> ${result.statusCode} ${result.statusText}",
                    logs = addLog(it.logs, result)
                )
            }
        }
    }

    fun onClearLogs() {
        _uiState.update {
            it.copy(
                logs = emptyList(),
                actionMessage = "Response log cleared."
            )
        }
    }

    fun onGenerateJwtClick() {
        val jwt = DemoJwtProvider.refreshToken()
        _uiState.update {
            it.copy(
                jwtToken = jwt,
                selectedTopicId = "security",
                actionMessage = "A new JWT was generated and attached to the Authorization header.",
                logs = addManualLog(
                    logs = it.logs,
                    method = "AUTH",
                    endpoint = "Authorization: Bearer <jwt>",
                    status = "JWT Created",
                    response = "alg=HS256, sub=student-42, exp=${jwt.expiresAtEpochSeconds}",
                    note = "The token was signed with HMAC-SHA256; in a real project, this signature is produced by the backend."
                )
            )
        }
    }

    fun onResetDemo() {
        nextLogId = 1
        repository = MockRepository()
        val jwt = DemoJwtProvider.refreshToken()
        _uiState.value = RestDemoUiState(
            jwtToken = jwt,
            actionMessage = "Demo reset."
        )
        refreshDemoData(addLog = true)
    }

    private fun refreshDemoData(addLog: Boolean) {
        viewModelScope.launch {
            setLoading(true)
            val leads = repository.getLeads(search = _uiState.value.searchQuery)
            val tasks = repository.getTasks()
            _uiState.update {
                it.copy(
                    isLoading = false,
                    leads = leads.body?.data.orEmpty(),
                    tasks = tasks.body?.data.orEmpty(),
                    actionMessage = if (addLog) "Initial data was loaded with GET." else it.actionMessage,
                    logs = if (addLog) addLog(it.logs, leads) else it.logs
                )
            }
        }
    }

    private fun setLoading(isLoading: Boolean) {
        _uiState.update { it.copy(isLoading = isLoading) }
    }

    private fun addLog(logs: List<ApiLogEntry>, result: DemoResult<*>): List<ApiLogEntry> {
        val status = "${result.statusCode} ${result.statusText}"
        val response = result.body?.let { body ->
            "message=${body.message ?: "-"}, page=${body.page ?: "-"}, totalPages=${body.totalPages ?: "-"}, data=${body.data}"
        } ?: "No response body"

        val entry = ApiLogEntry(
            id = nextLogId++,
            method = result.method,
            endpoint = result.endpoint,
            status = status,
            response = response,
            note = result.note
        )
        return (listOf(entry) + logs).take(8)
    }

    private fun addManualLog(
        logs: List<ApiLogEntry>,
        method: String,
        endpoint: String,
        status: String,
        response: String,
        note: String
    ): List<ApiLogEntry> {
        val entry = ApiLogEntry(
            id = nextLogId++,
            method = method,
            endpoint = endpoint,
            status = status,
            response = response,
            note = note
        )
        return (listOf(entry) + logs).take(8)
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
                            section.bullets.any { bullet -> bullet.lowercase().contains(query) }
                    }
            }
    }

    private fun topicTitle(topicId: String): String {
        return DemoContent.topics.firstOrNull { it.id == topicId }?.title ?: topicId
    }
}

data class RestDemoUiState(
    val topics: List<DemoTopic> = DemoContent.topics,
    val selectedTopicId: String = DemoContent.topics.first().id,
    val categoryFilter: DemoCategory = DemoCategory.ALL,
    val methodFilter: String = "ALL",
    val searchQuery: String = "",
    val isSearchVisible: Boolean = false,
    val isLoading: Boolean = false,
    val leads: List<Lead> = emptyList(),
    val tasks: List<Task> = emptyList(),
    val logs: List<ApiLogEntry> = emptyList(),
    val jwtToken: JwtTokenDetails = DemoJwtProvider.currentTokenDetails(),
    val actionMessage: String? = null
)
