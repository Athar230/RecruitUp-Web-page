# RecruitUp – Graduate Skills Leaderboard

RecruitUp is a full-stack web application designed to help recruiters identify promising graduate talent through performance in skills-based challenges rather than relying only on traditional CV screening.

The platform allows candidate challenge attempts to be stored and evaluated, with the strongest results displayed through a searchable leaderboard. Recruiters can use the leaderboard to identify high-performing candidates and filter results by factors such as challenge and minimum score.

## Key Features

- Records candidate attempts and challenge scores
- Ranks candidates using their strongest recorded performance
- Supports challenge-specific and minimum-score filtering
- Displays leaderboard results through a browser-based interface
- Connects a JavaScript frontend to Spring Boot REST APIs
- Uses structured user, challenge and attempt data
- Supports creating, updating and deleting attempt records
- Applies layered backend architecture for separation of responsibilities
- Includes authentication and role-aware application functionality

## Technology Stack

### Backend

- Java 17
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Spring Security
- REST APIs
- Maven

### Frontend

- HTML
- CSS
- JavaScript
- Fetch API

### Database

- H2 in-memory relational database
- JPA/Hibernate
- Relational data models and repository queries

### Development Practices

- Git and GitHub
- Agile/Scrum development
- Layered architecture
- Requirements analysis
- API testing
- Iterative integration and troubleshooting

## Application Architecture

The backend follows a layered structure:

```text
Controller → Service → Repository → H2 Database
```

- **Controllers** expose REST endpoints and process incoming requests.
- **Services** contain application and leaderboard logic.
- **Repositories** retrieve and maintain relational data through Spring Data JPA.
- **DTOs** control how application data is transferred through the API.
- **Frontend scripts** request API data and render results in the browser.

## Leaderboard Functionality

The leaderboard service retrieves candidate attempt records and produces a ranked view based on each candidate’s strongest qualifying result.

Its functionality includes:

- Retrieving leaderboard results across candidates
- Filtering results using a minimum score
- Retrieving results for a particular challenge
- Preventing lower-scoring attempts from replacing a candidate’s strongest result
- Converting attempt records into dedicated leaderboard response objects
- Displaying API results dynamically in the frontend

Example endpoint:

```http
GET /api/leaderboard
```

Optional minimum-score filter:

```http
GET /api/leaderboard?minScore=70
```

## Attempt Management

Attempt records can be created, updated and deleted through REST endpoints.

```http
POST /api/attempts
PUT /api/attempts/{attemptId}
DELETE /api/attempts/{attemptId}
```

These records connect candidates, challenges and performance scores used by the leaderboard.

## My Contributions

My principal contribution was the Skills Leaderboard and its supporting backend functionality.

I:

- Personally developed and tested Spring Boot REST API endpoints for retrieving leaderboard and attempt data
- Implemented leaderboard ranking and minimum-score filtering logic
- Connected attempt, challenge and user data to produce structured leaderboard results
- Built the data flow between the H2 database, backend services and JavaScript frontend
- Applied Controller, Service and Repository layers to keep the backend maintainable and clearly separated
- Integrated the API response with the frontend leaderboard display
- Tested and troubleshot frontend–backend integration
- Collaborated through Git within a full-stack development team
- Served as Scrum Master and Product Owner across multiple sprints
- Translated requirements into prioritised development tasks and supported delivery against sprint goals

RecruitUp was completed as a collaborative university project. Other team members contributed to additional areas of the wider platform.

## Repository Structure

```text
RecruitUp-Full-Stack-App/
├── back-end/
│   └── challengespage/
│       ├── src/main/java/
│       │   └── com/example/demo/
│       │       ├── Controllers/
│       │       ├── DTO/
│       │       ├── Models/
│       │       ├── Repos/
│       │       ├── Services/
│       │       └── security/
│       └── src/main/resources/
│           └── application.properties
│
├── front-end/
│   ├── Leaderboard/
│   ├── Recruiter Resources/
│   ├── Talent Search/
│   └── src/
│
└── design/
```

## Running the Backend

### Prerequisites

- Java 17
- Git
- A modern web browser

Clone the repository:

```bash
git clone https://github.com/Athar230/RecruitUp-Full-Stack-App.git
cd RecruitUp-Full-Stack-App/back-end/challengespage
```

On macOS or Linux:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

On Windows:

```powershell
mvnw.cmd spring-boot:run
```

The backend should start on:

```text
http://localhost:8080
```

## H2 Database

The project uses an in-memory H2 database configured with the following JDBC URL:

```text
jdbc:h2:mem:challengespage
```

The application’s database-initialisation profile can populate development data when the backend starts.

Because the database is held in memory, its data is reset when the application stops.

## JWT Configuration

The backend requires a JWT signing secret to be supplied through the environment. Do not commit this value to source control.

Generate a development secret, for example:

```bash
openssl rand -base64 32
```

Set the generated value before starting the backend:

```bash
export JWT_SECRET="replace-with-your-generated-secret"
```

On PowerShell:

```powershell
$env:JWT_SECRET="replace-with-your-generated-secret"
```

Token lifetime defaults to 28,800 seconds and can optionally be changed with `JWT_EXPIRATION_SECONDS`.

## Running the Frontend

The leaderboard frontend is located at:

```text
front-end/Leaderboard/src/Features/Leaderboard.html
```

Run the frontend through a local development server, such as the VS Code Live Server extension, while the Spring Boot backend is running on port `8080`.

The leaderboard JavaScript requests data from:

```text
http://localhost:8080/api/leaderboard
```

## What I Learned

This project strengthened my understanding of:

- Designing and implementing REST APIs
- Modelling relationships between application entities
- Querying and processing relational data
- Applying layered backend architecture
- Connecting frontend interfaces to backend services
- Testing and troubleshooting full-stack data flows
- Collaborating through Git in an Agile team
- Taking ownership of features within a larger shared codebase
- Communicating requirements and coordinating sprint delivery

## Project Status

RecruitUp is an academic full-stack prototype developed to demonstrate software-engineering, database, API-integration and Agile-development principles. It is not currently intended for production use.

## Author

**Athar Hussain**

- [GitHub](https://github.com/Athar230)
- [LinkedIn](https://www.linkedin.com/in/athar-hussain-1b333b244)
