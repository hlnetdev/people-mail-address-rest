# People – Mail - Address

Web service for managing people (full name, PIN, emails, addresses). Single server-rendered page with inline create/edit.

**Tech stack:** Spring Boot, Thymeleaf, Spring Data JPA, PostgreSQL, Lombok, MapStruct.

## Requirements

- Java 21+
- Docker

## Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/hlnetdev/people-mail-address-rest
   cd people-mail-address
   ```


## Run

```bash
docker compose up -d --build
```

First time: builds the app image, then starts PostgreSQL and the app. 
Later, if you haven’t changed code, `docker compose up -d` is enough. 


## UI
Open http://localhost:8080.
- **Search** – Enter name (case-insensitive) and submit.
- **Create person** – Click **Create Person**, fill the form, submit. **Cancel** hides the form.
- **Edit** – Click **Edit** on a person card; form appears on the same page. **Save** or **Cancel**.
- **Delete** – Click **Delete**, then confirm.
