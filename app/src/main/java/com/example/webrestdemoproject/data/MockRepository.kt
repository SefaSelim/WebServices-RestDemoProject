package com.example.webrestdemoproject.data

import kotlinx.coroutines.delay

class MockRepository {
    private var leads = mutableListOf(
        Lead(
            id = "1",
            name = "James Huang",
            role = "Mobile API Consumer",
            project = "Design Sprint",
            tags = listOf("LinkedIn", "Email"),
            status = "new",
            createdAt = "2026-06-01"
        ),
        Lead(
            id = "2",
            name = "Sarah Connor",
            role = "Backend Integration Lead",
            project = "AI Ethics",
            tags = listOf("GitHub", "OAuth"),
            status = "pending",
            createdAt = "2026-06-02"
        ),
        Lead(
            id = "3",
            name = "Roy Fielding",
            role = "REST Architecture Reference",
            project = "Doctoral Dissertation",
            tags = listOf("HTTP", "REST"),
            status = "new",
            createdAt = "2000-01-01"
        )
    )

    private var tasks = mutableListOf(
        Task(
            id = "101",
            title = "GET endpoint check",
            assignedTo = "Billy Zhang",
            role = "Mobile Developer",
            duration = "25 min",
            participants = listOf("Android", "Retrofit", "JSON"),
            dateTime = "2026.06.08 at 14:00",
            status = "active",
            createdAt = "2026-06-05"
        )
    )

    suspend fun getLeads(
        status: String? = null,
        search: String? = null,
        page: Int = 1,
        limit: Int = 10
    ): DemoResult<List<Lead>> {
        delay(250)
        val normalizedSearch = search?.trim()?.lowercase().orEmpty()
        val filtered = leads
            .filter { status == null || it.status == status }
            .filter {
                normalizedSearch.isBlank() ||
                    it.name.lowercase().contains(normalizedSearch) ||
                    it.role.lowercase().contains(normalizedSearch) ||
                    it.project.lowercase().contains(normalizedSearch) ||
                    it.tags.any { tag -> tag.lowercase().contains(normalizedSearch) }
            }
        val totalPages = ((filtered.size + limit - 1) / limit).coerceAtLeast(1)
        val pageItems = filtered.drop((page - 1).coerceAtLeast(0) * limit).take(limit)

        return DemoResult(
            method = "GET",
            endpoint = "/v1/leads?status=${status ?: "all"}&sort=createdAt&page=$page&limit=$limit",
            statusCode = 200,
            statusText = "OK",
            body = ApiResponse(
                data = pageItems,
                page = page,
                totalPages = totalPages,
                message = "Collection returned as application/json"
            ),
            note = "GET reads resources; the same request does not change data."
        )
    }

    suspend fun getTasks(): DemoResult<List<Task>> {
        delay(180)
        return DemoResult(
            method = "GET",
            endpoint = "/v1/tasks",
            statusCode = 200,
            statusText = "OK",
            body = ApiResponse(tasks.toList(), message = "Tasks returned as application/json"),
            note = "The task list was refreshed for the live demo panel."
        )
    }

    suspend fun createTask(): DemoResult<Task> {
        delay(300)
        val id = (tasks.maxOfOrNull { it.id.toIntOrNull() ?: 100 } ?: 100) + 1
        val newTask = Task(
            id = id.toString(),
            title = "Task created with POST",
            assignedTo = "Demo User $id",
            role = "API Consumer",
            duration = "15 min",
            participants = listOf("Client", "Server", "JSON"),
            dateTime = "2026.06.08 at 15:00",
            status = "pending",
            createdAt = "2026-06-08"
        )
        tasks.add(0, newTask)

        return DemoResult(
            method = "POST",
            endpoint = "/v1/tasks",
            statusCode = 201,
            statusText = "Created",
            body = ApiResponse(newTask, message = "Resource successfully created"),
            note = "POST creates a new resource and is not idempotent in this example."
        )
    }

    suspend fun replaceTask(id: String): DemoResult<Task> {
        delay(260)
        val index = tasks.indexOfFirst { it.id == id }
        if (index == -1) {
            return notFound("PUT", "/v1/tasks/$id", "Task resource does not exist.")
        }

        val replaced = tasks[index].copy(
            title = "Task fully replaced with PUT",
            assignedTo = "Replaced User",
            role = "Full Resource Replacement",
            duration = "30 min",
            participants = listOf("PUT", "Full Body", "Idempotent"),
            status = "replaced"
        )
        tasks[index] = replaced

        return DemoResult(
            method = "PUT",
            endpoint = "/v1/tasks/$id",
            statusCode = 200,
            statusText = "OK",
            body = ApiResponse(replaced, message = "Entire resource replaced"),
            note = "PUT produces the same result when repeated with the same body."
        )
    }

    suspend fun updateTaskStatus(id: String): DemoResult<Task> {
        delay(220)
        val index = tasks.indexOfFirst { it.id == id }
        if (index == -1) {
            return notFound("PATCH", "/v1/tasks/$id", "Task resource does not exist.")
        }

        val updated = tasks[index].copy(status = "notified")
        tasks[index] = updated

        return DemoResult(
            method = "PATCH",
            endpoint = "/v1/tasks/$id",
            statusCode = 200,
            statusText = "OK",
            body = ApiResponse(updated, message = "Only status field updated"),
            note = "PATCH updates only the status field in this demo."
        )
    }

    suspend fun deleteLead(id: String): DemoResult<Unit> {
        delay(220)
        val removed = leads.removeAll { it.id == id }
        if (!removed) {
            return notFound("DELETE", "/v1/leads/$id", "Lead resource does not exist.")
        }

        return DemoResult(
            method = "DELETE",
            endpoint = "/v1/leads/$id",
            statusCode = 204,
            statusText = "No Content",
            body = null,
            note = "A successful DELETE may return no response body."
        )
    }

    suspend fun getMissingLead(): DemoResult<Unit> {
        delay(150)
        return notFound("GET", "/v1/leads/999", "Resource does not exist.")
    }

    suspend fun triggerRateLimit(): DemoResult<Unit> {
        delay(150)
        return DemoResult(
            method = "GET",
            endpoint = "/v1/leads",
            statusCode = 429,
            statusText = "Too Many Requests",
            body = null,
            note = "Rate limit exceeded: brute-force and abusive traffic is limited this way."
        )
    }

    private fun <T> notFound(method: String, endpoint: String, note: String): DemoResult<T> {
        return DemoResult(
            method = method,
            endpoint = endpoint,
            statusCode = 404,
            statusText = "Not Found",
            body = null,
            note = note
        )
    }
}
