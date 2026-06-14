# Web Service REST Demo

An Android demo application built for a Mobile Programming course presentation about Web Services, REST architecture, HTTP methods, API design, status codes, security, JWT, GraphQL, and gRPC.

The app combines slide-like educational content with an interactive mock REST console. Users can browse REST topics, filter presentation pages, run simulated endpoint actions, inspect response logs, and generate a sample JWT authorization header.

## Screenshots

The screenshots are stored in `docs/screenshots`. The links below are intentionally numbered so the images can be replaced or remapped later without changing the README structure.

| 01 - Home | 02 - Security Filter |
| --- | --- |
| <img src="docs/screenshots/screenshot-01-home.png" width="260" alt="Home screen placeholder 01"> | <img src="docs/screenshots/screenshot-02-security.png" width="260" alt="Security screen placeholder 02"> |

| 03 - Security Details | 04 - JWT Demo | 05 - REST Console |
| --- | --- | --- |
| <img src="docs/screenshots/screenshot-03-security-details.png" width="220" alt="Security details placeholder 03"> | <img src="docs/screenshots/screenshot-04-jwt-demo.png" width="220" alt="JWT demo placeholder 04"> | <img src="docs/screenshots/screenshot-05-rest-console.png" width="220" alt="REST console placeholder 05"> |

## Project Purpose

This project is designed as a visual and practical companion for explaining RESTful web services in a mobile application context. Instead of only presenting static definitions, the app lets users interact with REST concepts through a mock workflow.

It focuses on:

- What web services are and why they matter.
- How REST differs from SOAP.
- The six REST architectural constraints.
- Resource-oriented URI design.
- HTTP methods such as GET, POST, PUT, PATCH, and DELETE.
- Correct use of HTTP status codes.
- API design practices such as pagination, filtering, sorting, and versioning.
- Stateless security with JWT.
- When GraphQL or gRPC may be better alternatives.

## Features

- Slide-style topic cards for REST presentation content.
- Search and category filtering across the presentation pages.
- Interactive method examples for common REST operations.
- Mock lead and task resources to demonstrate resource-based API behavior.
- Response log panel that records simulated endpoint calls and status codes.
- JWT generation demo with header, payload, token, and authorization header output.
- Security notes covering API keys, Basic Auth, OAuth 2.0, JWT, HTTPS, rate limiting, and common mistakes.
- Alternative API architecture overview for GraphQL and gRPC.

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Android ViewModel
- Kotlin Coroutines and StateFlow
- Retrofit API interface
- OkHttp and Gson dependencies
- Gradle Version Catalog

## App Structure

```text
app/src/main/java/com/example/webrestdemoproject/
+-- api/
|   +-- ApiService.kt
|   +-- NetworkModule.kt
+-- data/
|   +-- DemoContent.kt
|   +-- DemoJwtProvider.kt
|   +-- MockRepository.kt
|   +-- Models.kt
+-- ui/
|   +-- components/
|   +-- screens/
|   +-- theme/
+-- viewmodel/
|   +-- MainViewModel.kt
+-- MainActivity.kt
```

## How It Works

The application uses a local `MockRepository` to simulate REST behavior without requiring a live backend server. Actions such as reading leads, creating tasks, updating task status, deleting leads, and triggering sample error responses are modeled in memory.

The `MainViewModel` owns the UI state through `StateFlow`, updates the selected topic, applies filters, runs mock endpoint actions, and appends response log entries. Jetpack Compose renders the entire workspace from that state.

The `ApiService` and `NetworkModule` files show how a real Retrofit-based REST client could be structured, while the mock repository keeps the demo self-contained for classroom use.

## Running the Project

1. Clone the repository:

```bash
git clone https://github.com/SefaSelim/WebServices-RestDemoProject.git
```

2. Open the project in Android Studio.

3. Let Gradle sync the project.

4. Run the app on an Android emulator or a physical Android device.

You can also build from the command line:

```bash
./gradlew assembleDebug
```

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

## Demo Flow

1. Start on the main workspace screen.
2. Browse the presentation topics from the horizontal topic list.
3. Use the category filters to focus on API, security, architecture, alternatives, or summary content.
4. Open the REST API anatomy topic to run HTTP method examples.
5. Check the response log to see the simulated method, endpoint, status code, and response note.
6. Open the security section and generate a sample JWT authorization header.
7. Use the reset and clear actions to restart the demo state.

## Learning Outcomes

After exploring this app, a student should be able to explain:

- Why REST is an architectural style rather than a protocol.
- How stateless communication shapes REST API design.
- Why resources and nouns are preferred in URI design.
- How HTTP methods map to CRUD-like operations.
- Why status codes are part of the API contract.
- How JWT supports stateless authentication.
- When REST, GraphQL, or gRPC may be the better choice.

## Notes

This is an educational demo application. The REST operations are simulated locally and are intended to support a presentation, not to replace a production API client or backend service.
