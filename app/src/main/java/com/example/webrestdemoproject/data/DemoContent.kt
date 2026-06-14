package com.example.webrestdemoproject.data

object DemoContent {
    val topics = listOf(
        DemoTopic(
            id = "intro",
            title = "Web Services & REST",
            subtitle = "What is a web service, and what does REST represent?",
            category = DemoCategory.INTRO,
            slideNumbers = listOf(1, 2),
            tags = listOf("ARCHITECTURE", "API DESIGN", "HTTP"),
            sections = listOf(
                TopicSection(
                    title = "Web Service",
                    body = "A mechanism that allows systems to communicate with each other over a network, regardless of platform or programming language.",
                    bullets = listOf(
                        "A mobile app, web app, or another system can communicate with the same service.",
                        "The goal is to create a shared and understandable communication contract between client and server."
                    )
                ),
                TopicSection(
                    title = "REST",
                    body = "Representational State Transfer is an architectural style introduced by Roy Fielding in his 2000 doctoral dissertation.",
                    bullets = listOf(
                        "REST is not a protocol.",
                        "It is a set of design principles built on top of HTTP.",
                        "It uses standard HTTP methods.",
                        "Stateless by design: the server does not need to store session state.",
                        "Resource-oriented approach: operations are modeled around resources."
                    )
                )
            )
        ),
        DemoTopic(
            id = "soap-rest",
            title = "SOAP vs REST",
            subtitle = "Why is REST preferred so often in modern mobile APIs?",
            category = DemoCategory.INTRO,
            slideNumbers = listOf(3),
            tags = listOf("SOAP", "REST", "MOBILE"),
            sections = listOf(
                TopicSection(
                    title = "Key distinction",
                    body = "REST's simplicity and flexibility made it the dominant standard for modern web APIs, replacing SOAP in most new integrations.",
                    bullets = listOf(
                        "SOAP follows rigid, protocol-bound rules.",
                        "SOAP uses XML exclusively, which makes payloads more verbose.",
                        "The SOAP envelope structure adds extra overhead.",
                        "SOAP is still seen in enterprise systems, legacy integrations, and strict contracts.",
                        "REST is lightweight, flexible, and easier for mobile clients to consume.",
                        "REST supports formats such as JSON, XML, and plain text.",
                        "REST works well for public APIs that target high performance and low latency."
                    )
                )
            )
        ),
        DemoTopic(
            id = "constraints",
            title = "REST Constraints",
            subtitle = "The 6 architectural constraints that define RESTful systems",
            category = DemoCategory.ARCHITECTURE,
            slideNumbers = listOf(4, 5),
            tags = listOf("6 CONSTRAINTS", "SCALABILITY"),
            sections = listOf(
                TopicSection(
                    title = "Full REST compliance",
                    body = "Six constraints define a truly RESTful system. All must be satisfied for full compliance.",
                    bullets = listOf(
                        "Client-Server, Statelessness, and Cacheability are the first three constraints.",
                        "Layered System, Uniform Interface, and optional Code on Demand form the second group."
                    )
                )
            )
        ),
        DemoTopic(
            id = "anatomy",
            title = "REST API Anatomy",
            subtitle = "Resources, URIs, JSON, and HTTP methods",
            category = DemoCategory.API,
            slideNumbers = listOf(6),
            tags = listOf("URI", "JSON", "CRUD"),
            sections = listOf(
                TopicSection(
                    title = "Resource & URI",
                    body = "Everything in REST is a resource: a noun identified by a URI. Good URIs are predictable, plural, and hierarchical.",
                    bullets = listOf(
                        "Single resource example: /customers/128",
                        "Related records example: /customers/128/invoices",
                        "Versioned endpoint example: /api/v1/reports/monthly"
                    ),
                    codeLines = listOf(
                        "GET    /users/42",
                        "GET    /users/42/orders",
                        "POST   /products",
                        "PATCH  /orders/7",
                        "DELETE /orders/7"
                    )
                ),
                TopicSection(
                    title = "Data Format",
                    body = "JSON is the de facto standard for request and response payloads: lightweight, human-readable, and universally supported.",
                    bullets = listOf(
                        "Typical header: Content-Type: application/json",
                        "Typical fields: id, status, createdAt"
                    )
                )
            )
        ),
        DemoTopic(
            id = "status-codes",
            title = "HTTP Status Codes",
            subtitle = "The right code is a quality signal for API behavior",
            category = DemoCategory.API,
            slideNumbers = listOf(7),
            tags = listOf("2xx", "3xx", "4xx", "5xx"),
            sections = listOf(
                TopicSection(
                    title = "Core quality signal",
                    body = "Correct use of status codes is a core quality signal of a well-designed REST API.",
                    bullets = listOf(
                        "Never return 200 OK for an error.",
                        "2xx represents success, 4xx represents client errors, and 5xx represents server errors."
                    )
                )
            )
        ),
        DemoTopic(
            id = "best-practices",
            title = "API Best Practices",
            subtitle = "URI design, pagination, versioning, and JWT",
            category = DemoCategory.API,
            slideNumbers = listOf(8),
            tags = listOf("BEST PRACTICES", "JWT"),
            sections = listOf(
                TopicSection(
                    title = "Design with intent",
                    body = "Nouns in URIs, correct status codes, versioning, and JWT auth define a quality API.",
                    bullets = listOf(
                        "Use plural nouns: /users, /products.",
                        "Do not use verbs: /getUser or /createOrder is not good URI design.",
                        "Represent relationships with nesting: /users/123/orders.",
                        "Filtering, sorting, and pagination are handled with query parameters.",
                        "API versioning allows the API to evolve without breaking existing consumers.",
                        "For stateless security, JWT is sent in the Authorization header on every request."
                    )
                )
            )
        ),
        DemoTopic(
            id = "security",
            title = "REST Security",
            subtitle = "Authentication options and common security pitfalls",
            category = DemoCategory.SECURITY,
            slideNumbers = listOf(9),
            tags = listOf("API KEYS", "OAUTH 2.0", "JWT"),
            sections = listOf(
                TopicSection(
                    title = "Security matters",
                    body = "Implementing robust security measures is paramount for protecting data and maintaining trust in your API.",
                    bullets = listOf(
                        "API Keys are simple, unique strings for client identification.",
                        "Basic Auth sends username/password data Base64 encoded and requires HTTPS.",
                        "OAuth 2.0 is the industry-standard protocol for delegated authorization.",
                        "JWT is a compact, URL-safe, self-contained token format.",
                        "Lack of input validation creates SQL Injection and XSS risks.",
                        "Sensitive data must not leak through responses or error messages.",
                        "Broken authentication/authorization creates serious permission problems.",
                        "Insufficient rate limiting increases brute-force and abuse risk.",
                        "Use HTTPS instead of HTTP for sensitive communication."
                    )
                )
            )
        ),
        DemoTopic(
            id = "alternatives",
            title = "Alternatives",
            subtitle = "Which problems do GraphQL and gRPC solve compared to REST?",
            category = DemoCategory.ALTERNATIVES,
            slideNumbers = listOf(10),
            tags = listOf("GRAPHQL", "GRPC", "HTTP/2"),
            sections = listOf(
                TopicSection(
                    title = "Choose based on use case",
                    body = "REST remains the default choice for most public APIs. GraphQL and gRPC solve specific pain points; choose based on your use case, not hype.",
                    bullets = listOf(
                        "REST is a strong default for public-facing web and mobile APIs.",
                        "GraphQL is more suitable for complex, dynamic data queries.",
                        "gRPC is a high-performance choice for internal microservices."
                    )
                )
            )
        ),
        DemoTopic(
            id = "takeaways",
            title = "Key Takeaways",
            subtitle = "A short summary of the presentation",
            category = DemoCategory.SUMMARY,
            slideNumbers = listOf(11, 12),
            tags = listOf("SUMMARY", "THANKS"),
            sections = listOf(
                TopicSection(
                    title = "REST is a style",
                    bullets = listOf(
                        "REST is not a protocol; it is a set of constraints built on HTTP principles.",
                        "Statelessness, uniform interface, and layering are critical for scalability.",
                        "Nouns in URIs, correct status codes, versioning, and JWT auth define quality API design.",
                        "GraphQL is useful for flexible queries; gRPC is useful for high-performance internal services.",
                        "Good API design is invisible to the consumer: it simply works, scales, and never surprises.",
                        "Thanks for Listening!"
                    )
                )
            )
        )
    )

    val comparisonRows = listOf(
        ComparisonRow("Rules", "Rigid, protocol-bound rules", "Lightweight and flexible"),
        ComparisonRow("Payload", "Exclusively XML; verbose payloads", "Supports JSON, XML, and plain text"),
        ComparisonRow("Overhead", "Heavy envelope structure adds overhead", "High performance, low latency"),
        ComparisonRow("Common use", "Enterprise systems, legacy integrations, strict contracts", "Public APIs, mobile apps, modern web backends"),
        ComparisonRow("Strength", "Formal security, reliability, transaction support", "Resource-based CRUD operations"),
        ComparisonRow("Tooling", "Complex tooling required", "Easy to consume from any client")
    )

    val constraints = listOf(
        ConstraintInfo(1, "Client-Server", "UI and data storage are separated, enabling independent evolution of each side."),
        ConstraintInfo(2, "Statelessness", "The server holds no session state. Each request must contain all necessary context."),
        ConstraintInfo(3, "Cacheability", "Responses must declare whether they are cacheable, reducing redundant server calls."),
        ConstraintInfo(4, "Layered System", "The client cannot tell if it is connected directly to the server or an intermediary."),
        ConstraintInfo(5, "Uniform Interface", "A consistent, standardized interface decouples and simplifies the overall architecture."),
        ConstraintInfo(6, "Code on Demand", "Servers can extend client functionality by transferring executable code.", isOptional = true)
    )

    val methodExamples = listOf(
        HttpMethodInfo("GET", "Retrieve resource", "Yes", "GET /users/42", "GET /v1/leads", "Safe read operation; repeated calls do not change data."),
        HttpMethodInfo("POST", "Create new resource", "No", "POST /orders", "POST /v1/tasks", "Creates a new task and returns 201 Created."),
        HttpMethodInfo("PUT", "Replace entire resource", "Yes", "PUT /profiles/42", "PUT /v1/tasks/101", "Replaces the full representation of a task."),
        HttpMethodInfo("PATCH", "Partial update", "Yes", "PATCH /orders/7", "PATCH /v1/tasks/101", "Updates only the status field in this demo."),
        HttpMethodInfo("DELETE", "Remove resource", "Yes", "DELETE /orders/7", "DELETE /v1/leads/1", "Removes a lead and returns 204 No Content.")
    )

    val statusGroups = listOf(
        StatusCodeGroup(
            family = "2xx",
            title = "Success",
            items = listOf(
                StatusCodeInfo("200", "OK", "Request succeeded"),
                StatusCodeInfo("201", "Created", "Resource successfully created"),
                StatusCodeInfo("204", "No Content", "Success, no body returned")
            )
        ),
        StatusCodeGroup(
            family = "3xx",
            title = "Redirection",
            items = listOf(
                StatusCodeInfo("301", "Moved Permanently", "Resource has a new permanent URL")
            )
        ),
        StatusCodeGroup(
            family = "4xx",
            title = "Client Errors",
            items = listOf(
                StatusCodeInfo("400", "Bad Request", "Malformed syntax"),
                StatusCodeInfo("401", "Unauthorized", "Authentication required"),
                StatusCodeInfo("403", "Forbidden", "Authenticated, but not allowed"),
                StatusCodeInfo("404", "Not Found", "Resource does not exist"),
                StatusCodeInfo("409", "Conflict", "Request conflicts with current state"),
                StatusCodeInfo("429", "Too Many Requests", "Rate limit exceeded")
            )
        ),
        StatusCodeGroup(
            family = "5xx",
            title = "Server Errors",
            items = listOf(
                StatusCodeInfo("500", "Internal Server Error", "Unexpected server failure"),
                StatusCodeInfo("502", "Bad Gateway", "Invalid upstream response"),
                StatusCodeInfo("503", "Service Unavailable", "Server temporarily down")
            )
        )
    )

    val bestPractices = listOf(
        BestPracticeInfo("Nouns Over Verbs", "Use plural nouns and model resources, not actions.", "/users, /products; not /getUser or /createOrder"),
        BestPracticeInfo("Relational URI Structure", "Express relationships via nesting.", "/users/123/orders"),
        BestPracticeInfo("Filtering, Sorting & Pagination", "Use query parameters for collection controls.", "/users?role=admin&sort=created&page=2&limit=20"),
        BestPracticeInfo("API Versioning", "Prefix routes with a version and avoid breaking existing consumers.", "/v1/users, /v2/users"),
        BestPracticeInfo("Stateless Security with JWT", "Send self-contained signed tokens in the Authorization header on every request.", "Authorization: Bearer <jwt>")
    )

    val securityItems = listOf(
        SecurityInfo("API Keys", "Simple, unique string for client identification. Best for public data access, not sensitive operations."),
        SecurityInfo("Basic Auth", "Username/password sent Base64 encoded. Requires HTTPS for security; often used for internal services."),
        SecurityInfo("OAuth 2.0", "Industry-standard protocol for delegated authorization. Grants limited access without sharing credentials."),
        SecurityInfo("JWT", "Compact, URL-safe, self-contained tokens for transmitting information. Ideal for stateless authentication.")
    )

    val securityPitfalls = listOf(
        SecurityInfo("Lack of input validation", "SQL Injection and XSS attacks become possible when input is not validated."),
        SecurityInfo("Sensitive data exposure", "Confidential information must not be returned in responses or error messages."),
        SecurityInfo("Broken authentication/authorization", "Authentication and authorization checks must be handled separately and reliably."),
        SecurityInfo("Insufficient rate limiting", "A 429 strategy helps limit brute-force attempts and abusive traffic."),
        SecurityInfo("HTTP instead of HTTPS", "Unencrypted HTTP must not be used for sensitive communication.")
    )

    val alternatives = listOf(
        AlternativeInfo(
            name = "GraphQL",
            origin = "Meta (2015)",
            description = "Clients request exactly the data they need: no more, no less. This avoids over-fetching and under-fetching in complex UIs.",
            features = listOf("Single flexible endpoint", "Strongly typed schema", "Ideal for complex, nested data"),
            bestFit = "Complex, dynamic data queries"
        ),
        AlternativeInfo(
            name = "gRPC",
            origin = "Google",
            description = "Built on HTTP/2 with binary Protobuf serialization for high-throughput microservice communication.",
            features = listOf("Bidirectional streaming", "Extremely low latency", "Strong typing via .proto contracts"),
            bestFit = "Internal microservices"
        )
    )
}
