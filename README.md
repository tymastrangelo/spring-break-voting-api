# Spring Break Voting API

A Spring Boot REST API for creating spring break destinations, registering people, and collecting ranked destination votes.

## Tech Stack

- Java 21
- Spring Boot 4.0.3
- Maven Wrapper (`./mvnw`)
- In-memory storage (`List` / `Map` in service layer)

## Project Features

- Create and manage spring break locations
- Filter locations by region
- Register people who can vote
- Enforce one vote per person
- Submit ranked destination choices (1st, 2nd, 3rd)
- Update an existing vote for a person

## API Base URL

- Local: `http://localhost:8080/springbreak`
- EC2: `http://<EC2_PUBLIC_IP>:8080/springbreak`

## Data Model

### `Location`

```json
{
  "id": "uuid-generated-by-server",
  "locationName": "San Francisco",
  "pictureURL": "https://example.com/image.jpg",
  "region": "US_WEST"
}
```

### `Person`

```json
{
  "id": "uuid-generated-by-server",
  "personName": "Taylor"
}
```

### `Vote`

```json
{
  "id": "uuid-generated-by-server",
  "voter": { "id": "...", "personName": "Taylor" },
  "choice1": { "id": "...", "locationName": "...", "pictureURL": "...", "region": "..." },
  "choice2": { "id": "...", "locationName": "...", "pictureURL": "...", "region": "..." },
  "choice3": { "id": "...", "locationName": "...", "pictureURL": "...", "region": "..." }
}
```

### `VoteSubmission` (request body for create/update vote)

```json
{
  "voterId": "person-id",
  "locationChoice1": "location-id-1",
  "locationChoice2": "location-id-2",
  "locationChoice3": "location-id-3"
}
```

### `Region` Enum Values

- `US_SOUTHEAST`
- `US_WEST`
- `US_SOUTHWEST`
- `MEXICO`
- `CARIBBEAN`

## Endpoints

All routes are prefixed with `/springbreak`.

### Health/Sample

- `GET /`
  - Returns a sample `Location` object.

### Locations

- `POST /location`
  - Create a location.
- `GET /locations`
  - Get all locations.
- `GET /location/{id}`
  - Get one location by ID.
- `GET /locations/region/{region}`
  - Get locations filtered by region enum.
- `PUT /location/{id}`
  - Update a location by ID.

### People

- `POST /person`
  - Create a person.
- `GET /people`
  - Get all people.
- `GET /person/{id}`
  - Get one person by ID.

### Votes

- `POST /vote`
  - Create a vote for a person using `VoteSubmission`.
  - Validates:
    - Voter exists
    - Voter has not already voted
    - All selected locations exist
- `GET /votes`
  - Get all votes.
- `GET /vote/person/{id}`
  - Get the vote for a person.
- `GET /votes/location/{id}`
  - Get all votes that include a specific location in any choice slot.
- `PUT /vote/person/{id}`
  - Update a person's vote choices.

## Common Error Responses

- `404 Not Found`
  - Person, vote, or location not found for lookup/update endpoints.
- `400 Bad Request`
  - Vote creation/update validation failed (missing voter, duplicate vote, invalid locations).

## Run Locally

### 1. Start the app

```bash
./mvnw spring-boot:run
```

### 2. Build JAR

```bash
./mvnw clean package
```

### 3. Run packaged JAR

```bash
java -jar target/springbreak-0.0.1-SNAPSHOT.jar
```

The app starts on port `8080` by default.

## Deploy on AWS EC2

### Prerequisites

- EC2 instance running Linux (Amazon Linux or Ubuntu)
- Java 21 installed on the instance
- Port `8080` open in EC2 Security Group inbound rules
- App code present on instance (via `git clone`, SCP, or CI/CD)

### Quick deploy steps

```bash
# 1) Build
./mvnw clean package

# 2) Run in background
nohup java -jar target/springbreak-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

# 3) Verify process
ps -ef | grep springbreak

# 4) Verify endpoint
curl http://localhost:8080/springbreak/
```

### Optional production hardening

- Use `systemd` to run as a service (auto-restart on reboot/failure)
- Put Nginx in front of the app for reverse proxy and TLS
- Restrict Security Group access to trusted IPs during development

## Postman Testing Guide

### Recommended environment variables

Create a Postman environment with:

- `baseUrl` = `http://localhost:8080/springbreak` (local)
- or `baseUrl` = `http://<EC2_PUBLIC_IP>:8080/springbreak` (EC2)
- `personId`
- `locationId1`
- `locationId2`
- `locationId3`

### Suggested test sequence

1. `POST {{baseUrl}}/location` (create location #1)
2. `POST {{baseUrl}}/location` (create location #2)
3. `POST {{baseUrl}}/location` (create location #3)
4. `POST {{baseUrl}}/person` (create voter)
5. `POST {{baseUrl}}/vote` (submit ranked choices)
6. `GET {{baseUrl}}/votes` (verify vote exists)
7. `PUT {{baseUrl}}/vote/person/{{personId}}` (update vote)

### Example Postman request bodies

Create location:

```json
{
  "locationName": "Cancun",
  "pictureURL": "https://example.com/cancun.jpg",
  "region": "MEXICO"
}
```

Create person:

```json
{
  "personName": "Taylor"
}
```

Create vote:

```json
{
  "voterId": "{{personId}}",
  "locationChoice1": "{{locationId1}}",
  "locationChoice2": "{{locationId2}}",
  "locationChoice3": "{{locationId3}}"
}
```

## Important Notes

- Data is stored in memory only. Restarting the application clears all locations, people, and votes.
- IDs are generated server-side as UUID strings.
- This is a good foundation for adding persistence (for example, PostgreSQL + Spring Data JPA).

## Future Improvements

- Add a persistent database layer
- Add request validation annotations (`@Valid`)
- Add OpenAPI/Swagger docs
- Add authentication/authorization
- Add more automated tests for controllers and services
