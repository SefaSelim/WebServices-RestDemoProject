package com.example.webrestdemoproject.data

data class Lead(
    val id: String,
    val name: String,
    val role: String,
    val project: String,
    val tags: List<String>,
    val status: String,
    val createdAt: String
)

data class Task(
    val id: String,
    val title: String,
    val assignedTo: String,
    val role: String,
    val duration: String,
    val participants: List<String>,
    val dateTime: String,
    val status: String,
    val createdAt: String
)

data class ApiResponse<T>(
    val data: T,
    val page: Int? = null,
    val totalPages: Int? = null,
    val message: String? = null
)

data class DemoResult<T>(
    val method: String,
    val endpoint: String,
    val statusCode: Int,
    val statusText: String,
    val body: ApiResponse<T>? = null,
    val note: String
)

data class ApiLogEntry(
    val id: Int,
    val method: String,
    val endpoint: String,
    val status: String,
    val response: String,
    val note: String
)

data class JwtTokenDetails(
    val token: String,
    val headerJson: String,
    val payloadJson: String,
    val issuedAtEpochSeconds: Long,
    val expiresAtEpochSeconds: Long
)

enum class DemoCategory(val label: String) {
    ALL("All"),
    INTRO("Intro"),
    ARCHITECTURE("Architecture"),
    API("API"),
    SECURITY("Security"),
    ALTERNATIVES("Alternatives"),
    SUMMARY("Summary")
}

data class TopicSection(
    val title: String,
    val body: String? = null,
    val bullets: List<String> = emptyList(),
    val codeLines: List<String> = emptyList()
)

data class DemoTopic(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: DemoCategory,
    val slideNumbers: List<Int>,
    val tags: List<String>,
    val sections: List<TopicSection>
)

data class ComparisonRow(
    val title: String,
    val soap: String,
    val rest: String
)

data class ConstraintInfo(
    val order: Int,
    val title: String,
    val detail: String,
    val isOptional: Boolean = false
)

data class HttpMethodInfo(
    val method: String,
    val action: String,
    val idempotent: String,
    val example: String,
    val demoEndpoint: String,
    val note: String
)

data class StatusCodeInfo(
    val code: String,
    val title: String,
    val detail: String
)

data class StatusCodeGroup(
    val family: String,
    val title: String,
    val items: List<StatusCodeInfo>
)

data class BestPracticeInfo(
    val title: String,
    val detail: String,
    val example: String
)

data class SecurityInfo(
    val title: String,
    val detail: String
)

data class AlternativeInfo(
    val name: String,
    val origin: String,
    val description: String,
    val features: List<String>,
    val bestFit: String
)
