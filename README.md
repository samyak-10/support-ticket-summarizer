# Support Ticket Summarizer

## 1. Project Overview
IMAGE : PROJECT OVERVIEW
![Project Overview](docs/image/1.%20project-overview.png)

Support Ticket Summarizer is an AI-powered REST API application built using **Java, Spring Boot, Spring AI, and OpenRouter**.

Customer support teams often receive lengthy complaints containing multiple issues, unnecessary details, and repeated information. Reading and understanding every complaint takes time.

This application simplifies that process by accepting customer complaints through a REST API and using a Large Language Model (LLM) to generate short, meaningful summaries.

The application uses **Spring AI's ChatClient** to communicate with an LLM hosted through OpenRouter. The generated summary highlights the customer's main problem and requested resolution in two concise sentences.

## Project Objectives

- Automate the summarization of lengthy customer complaints.
- Reduce the time required to understand customer issues.
- Generate concise summaries while preserving important information.
- Demonstrate the integration of LLM APIs into a Spring Boot application.
- Build a REST API that can be tested and consumed by external applications.

## Key Features

- REST API for receiving customer complaints.
- AI-powered complaint summarization.
- Integration with OpenRouter using Spring AI.
- Configurable LLM model.
- Structured JSON request and response.
- Secure API key configuration using environment variables.




## 2. Technology Stack
IMAGE: TECH STACK
![Technology Stack](docs/image/2.%20technology-stack.png)

The project uses the following technologies:

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language used to develop the application. |
| Spring Boot 4.2.0 | Provides the framework for building and running the REST API. |
| Spring WebMVC | Handles HTTP requests and REST endpoints. |
| Spring AI | Simplifies communication between the Spring Boot application and the LLM. |
| Spring AI ChatClient | Sends prompts to the LLM and retrieves generated responses. |
| OpenRouter | Provides API access to the selected LLM. |
| NVIDIA Nemotron 3 Ultra | The LLM used to generate customer complaint summaries. |
| Maven | Manages project dependencies and builds the application. |
| Lombok | Reduces boilerplate Java code using annotations. |
| Postman | Tests the REST API by sending HTTP requests and viewing responses. |
| Git and GitHub | Track source code changes and host the project repository. |

### Why Spring AI and OpenRouter?

Spring AI provides a convenient abstraction for interacting with Large Language Models from Java applications.

OpenRouter acts as the model API provider. It allows the application to access the selected NVIDIA Nemotron model through an OpenAI-compatible API.

Spring AI's `ChatClient` handles the interaction, so we do not need to manually construct HTTP requests and parse LLM responses.

## 3. System Architecture
IMAGE: System architechure
![System Architecture](docs/image/3.%20system-architecture.png)

The Support Ticket Summarizer follows a layered architecture in which each component is responsible for a specific task.

The application follows a request-response flow, starting when a customer submits a complaint and ending when the AI-generated summary is returned.

### Main Components

**1. Controller Layer – SummaryController**

- Exposes the REST endpoint `POST /api/summarize`.
- Receives customer complaint data in JSON format.
- Passes the complaint to the SummaryService.
- Returns the generated summary as a JSON response.

**2. Request and Response DTOs**

- `SummaryRequest` represents the incoming customer complaint.
- `SummaryResponse` represents the generated summary.
- DTOs provide a structured format for API communication.

**3. Service Layer – SummaryService**

- Contains the application's summarization logic.
- Receives the complaint from the controller.
- Prepares the prompt with summarization instructions.
- Uses Spring AI's ChatClient to communicate with the LLM.
- Returns the generated summary to the controller.

**4. AI Configuration – AIConfig**

- Creates and configures the ChatClient bean.
- Uses Spring's dependency injection to make ChatClient available to the service.

**5. Spring AI ChatClient**

- Provides a convenient interface for interacting with the LLM.
- Sends the prompt to the configured model provider.
- Retrieves the generated response.

**6. OpenRouter and NVIDIA Nemotron**

- OpenRouter provides the API endpoint and handles communication with the selected model.
- NVIDIA Nemotron processes the prompt and generates the complaint summary.

### Request and Response Flow

1. Postman sends a customer complaint to the Spring Boot REST API.
2. SummaryController receives the request and maps the JSON data to SummaryRequest.
3. SummaryController calls SummaryService.
4. SummaryService prepares a prompt containing the complaint and summarization instructions.
5. ChatClient sends the prompt to OpenRouter.
6. OpenRouter forwards the request to the NVIDIA Nemotron model.
7. The model generates a concise summary.
8. The generated text is returned through ChatClient to SummaryService.
9. SummaryController places the summary into SummaryResponse.
10. Spring Boot returns the final JSON response to Postman.

## Project Structure

The project follows a package-based structure to separate API handling, business logic, configuration, and data transfer objects.

```text
support-ticket-summarizer/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/samyak/support_ticket_summarizer/
│   │   │       │
│   │   │       ├── config/
│   │   │       │   └── AIConfig.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   ├── HealthController.java
│   │   │       │   └── SummaryController.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   ├── request/
│   │   │       │   │   └── SummaryRequest.java
│   │   │       │   │
│   │   │       │   └── response/
│   │   │       │       └── SummaryResponse.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── SummaryService.java
│   │   │       │
│   │   │       └── SupportTicketSummarizerApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── docs/
│   └── images/
│       ├── project-overview.png
│       ├── technology-stack.png
│       └── system-architecture.png
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── .gitignore
└── README.md
```

### Package and File Responsibilities

| Package / File | Responsibility |
|---|---|
| `config` | Contains application configuration and ChatClient bean creation. |
| `AIConfig.java` | Configures Spring AI ChatClient. |
| `controller` | Handles incoming HTTP requests and sends responses. |
| `HealthController.java` | Provides an endpoint to check application availability. |
| `SummaryController.java` | Exposes the complaint summarization REST endpoint. |
| `dto/request` | Contains request DTO classes. |
| `SummaryRequest.java` | Holds the customer's complaint. |
| `dto/response` | Contains response DTO classes. |
| `SummaryResponse.java` | Holds the generated summary. |
| `service` | Contains the application's business logic. |
| `SummaryService.java` | Prepares prompts and communicates with the LLM using ChatClient. |
| `application.properties` | Stores application and AI provider configuration. |
| `pom.xml` | Manages project dependencies and build configuration. |

### Application Entry Point

`SupportTicketSummarizerApplication.java` is the main entry point of the Spring Boot application. It starts the application and enables Spring Boot's component scanning and auto-configuration.

## 4. Application Workflow
IMAGE: APPLICATION WORKFLOW
![End-to-End Application Workflow](docs/image/4.%20end-to-End%20Application%20Workflow%20.png)
The application follows a request-response lifecycle to transform lengthy customer complaints into concise summaries.

### 1. Submit Customer Complaint

The user sends an HTTP POST request to `/api/summarize` using Postman.

The request contains the customer's complaint in JSON format.

### 2. Receive and Map the Request

`SummaryController` receives the incoming HTTP request.

Spring Boot uses the `@RequestBody` annotation to convert the incoming JSON into a `SummaryRequest` Java object.

### 3. Pass Data to the Service Layer

The controller extracts the complaint from `SummaryRequest` and passes it to `SummaryService`.

Constructor-based dependency injection is used to access the service.

### 4. Prepare the AI Prompt

`SummaryService` creates a prompt containing the customer complaint and instructions for generating a concise summary.

The prompt instructs the model to:
- Generate exactly two short sentences.
- Keep the summary under 40 words.
- Include the main problem and requested resolution.
- Avoid unnecessary details and repeated information.

### 5. Send Request Through Spring AI

Spring AI's `ChatClient` sends the prompt to the configured LLM provider.

The `.call()` method initiates the model interaction.

### 6. Generate Summary Using the LLM

OpenRouter receives the request and routes it to the configured NVIDIA Nemotron 3 Ultra model.

The model processes the complaint and generates a concise summary.

### 7. Retrieve the Generated Response

The generated response is returned to Spring AI.

The `.content()` method extracts the generated text from the response.

### 8. Return the API Response

`SummaryService` returns the generated summary to `SummaryController`.

The controller places it inside a `SummaryResponse` object.

Spring Boot converts the response object into JSON and sends it back to the client.

### Summary of the Workflow

Customer Complaint → Controller → Request DTO → Service → ChatClient → OpenRouter → NVIDIA Nemotron → Generated Summary → Response DTO → Client


## Spring AI and OpenRouter Integration
IMAGE : SPRING AI AND OPENROUTER
![Spring AI and OpenRouter Integration](docs/image/5.%20spring-ai-openrouter-integration.png)

The application uses Spring AI to communicate with a Large Language Model (LLM) through OpenRouter.

Spring AI simplifies LLM integration by providing `ChatClient`, which handles communication with the model without requiring us to manually construct HTTP requests and process API responses.

### 1. Spring AI Dependency Management

Spring AI dependencies are added through Maven in `pom.xml`.

The Spring AI BOM (Bill of Materials) manages compatible dependency versions centrally. This avoids specifying a version separately for every Spring AI dependency.

The project uses the Spring AI OpenAI starter:

`spring-ai-starter-model-openai`

Although the starter is named OpenAI, it can also communicate with OpenRouter because OpenRouter provides an OpenAI-compatible API.

### 2. OpenRouter Configuration

OpenRouter acts as the external API provider between the Spring Boot application and the selected LLM.

The application is configured using the following properties in `application.properties`:

```properties
spring.ai.openai.base-url=https://openrouter.ai/api/v1
spring.ai.openai.api-key=${OPENROUTER_API_KEY}
spring.ai.openai.chat.options.model=nvidia/nemotron-3-ultra-550b-a55b:free
```

**Configuration details:**

- `base-url`: Specifies the OpenRouter API base URL.
- `api-key`: Reads the API key from an environment variable.
- `model`: Specifies the model used to generate summaries.

### 3. API Key Management

An API key is required to authenticate requests sent to OpenRouter.

Instead of storing the key directly in the application properties file, the application reads it from an environment variable named `OPENROUTER_API_KEY`.

This keeps the actual API key separate from the source code and reduces the risk of accidentally exposing it on GitHub.

### 4. ChatClient Configuration

The `AIConfig` class creates a Spring AI `ChatClient` bean.

```java
@Configuration
public class AIConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }
}
```

Spring Boot provides the `ChatClient.Builder` through Spring AI auto-configuration. The resulting ChatClient is registered as a Spring bean and injected into `SummaryService`.

### 5. Sending Prompts to the LLM

The `SummaryService` uses ChatClient to send the customer complaint along with summarization instructions.

```java
chatClient.prompt()
    .user("Summarize the customer complaint...")
    .call()
    .content();
```

- `prompt()` starts building the prompt.
- `user()` supplies the complaint and instructions.
- `call()` sends the request and waits for the model response.
- `content()` extracts the generated text.

### 6. LLM Response

OpenRouter processes the API request and provides access to the configured NVIDIA Nemotron 3 Ultra model.

The model analyzes the complaint and generates a concise summary based on the instructions provided in the prompt.

The generated text is then returned to the Spring Boot application through Spring AI.

### Integration Summary

Spring Boot → Spring AI ChatClient → OpenRouter API → NVIDIA Nemotron 3 Ultra → Generated Summary

This integration allows the application to use an external LLM without implementing low-level HTTP communication manually.


IMAGE --5

## 7. REST API Documentation

The application provides a REST API that accepts customer complaints and returns AI-generated summaries.

### 7.1 Health Check API

This endpoint checks whether the Spring Boot application is running.

| Property | Value |
|---|---|
| HTTP Method | `GET` |
| Endpoint | `/api/health` |
| Full URL | `http://localhost:8080/api/health` |

**Successful Response:**

```text
Application is running
```

### 7.2 Summarize Complaint API

This is the main API endpoint. It accepts a customer complaint in JSON format and returns a short summary generated by the AI model.

| Property | Value |
|---|---|
| HTTP Method | `POST` |
| Endpoint | `/api/summarize` |
| Full URL | `http://localhost:8080/api/summarize` |
| Content-Type | `application/json` |

**Request Body:**

Send the complaint as JSON:

```json
{
  "complaint": "I ordered a pizza two hours ago. It has not arrived. I tried calling the restaurant multiple times, but nobody answered."
}
```

**Successful Response:**

```json
{
  "summary": "The customer's pizza order has not arrived, and the restaurant is not responding to calls. The customer needs the order delivered or an appropriate resolution."
}
```

*Note: The response above is an illustrative example. The actual summary depends on the complaint and the AI model's response.*

### 7.3 How to Test Using Postman

1. Start the Spring Boot application.
2. Open Postman and create a new HTTP request.
3. Select the `POST` method.
4. Enter `http://localhost:8080/api/summarize`.
5. Open the **Body** tab and select **raw → JSON**.
6. Paste the request JSON shown above.
7. Click **Send**.
8. Check the response returned by the application.

### 7.4 Expected Result

The API returns a JSON response containing the AI-generated summary. The summary is designed to communicate the main customer problem and requested resolution in two short sentences.

IMAGE - Authencation Token
![Authentication Token](docs/image/6.%20AUTHENCATION%20TOKEN.png)image: request and summary response

IMAGE : FINAL RESULT : request and summarized response
![Final Request and Summarized Response](docs/image/7.%20FINAL%20REQUEST%20AND%20SUMMARIZED%20RESPONSE.png)
