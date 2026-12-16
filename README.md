# AI BuildPilot

**AI BuildPilot** is an AI-powered application builder that transforms natural-language prompts into web applications.

Users can describe the application they want to build, and AI generates the corresponding HTML, CSS, and JavaScript.

The project uses Java and Spring Boot for backend development and integrates the Groq API for AI-powered code generation.

## Technology Stack

- **Java** – Backend programming language
- **Spring Boot** – Backend application framework
- **Spring MVC** – Handles HTTP requests and responses
- **HTML, CSS, JavaScript** – Frontend development
- **Groq API** – AI-powered code generation
- **Jackson** – JSON serialization and deserialization
- **Java HttpClient** – HTTP communication with the Groq API
- **Maven** – Dependency management and project build tool

  ## Application Workflow

1. The user enters an application description in the frontend.
2. JavaScript captures the prompt and converts it into JSON.
3. An HTTP POST request sends the JSON data to the Spring Boot backend.
4. The BuildController receives the request using `@RequestBody`.
5. The controller calls the BuildService to process the request.
6. BuildService creates a request for the Groq API.
7. Java HttpClient sends the request to Groq over HTTP.
8. Groq processes the prompt and generates application code.
9. Groq returns the generated content in a JSON response.
10. Jackson processes the JSON response and extracts the generated HTML.
11. The backend sends the generated HTML to the frontend.
12. JavaScript displays the generated application inside an iframe.

### Architecture

```text
User
  |
  v
HTML / CSS / JavaScript
  |
  v
HTTP POST Request (JSON)
  |
  v
BuildController
  |
  v
BuildService
  |
  v
Java HttpClient
  |
  v
Groq API
  |
  v
AI Generated HTML
  |
  v
JSON Response
  |
  v
BuildService
  |
  v
BuildController
  |
  v
Frontend JavaScript
  |
  v
iframe Preview
```
## Setup and Installation

### Prerequisites

- Java 21 or compatible JDK
- Maven
- Groq API Key
- Eclipse IDE or any Java IDE

### Steps to Run

1. Clone the repository:

```bash
git clone https://github.com/ArpanIndrajit/AI-BuildPilot.git
```

2. Navigate to the project directory:

```bash
cd AI-BuildPilot
```

3. Configure your Groq API key as an environment variable named `GROQ_API_KEY`.

4. Open the project in Eclipse or another Java IDE.

5. Run the `AiBuildPilotApplication.java` class as a Spring Boot application.

6. Open your browser and visit:

```text
http://localhost:8080
```

### Security

The Groq API key should be configured through an environment variable rather than hardcoded in the source code. Never commit API keys or credentials to GitHub.

## Features

- Natural-language prompt input
- AI-powered HTML generation
- Backend integration with Groq API
- JSON-based frontend and backend communication
- Generated application preview using an iframe

## Future Enhancements

- AI-powered application modification through chat
- Code editor and generated code viewer
- Project saving and management using MySQL
- User authentication and authorization
- Automated application testing and error correction
- One-click application deployment

## Author

**Arpan Indrajit**

GitHub: https://github.com/ArpanIndrajit

---

*AI BuildPilot – Turning ideas into applications with AI.*
