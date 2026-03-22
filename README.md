# NLP SQL Spring Boot Demo

This is a **Spring Boot NLP-only demo** that converts a small set of English questions into parameterized SQL for SQL Server.

It does **not** use an LLM. It uses:
- query normalization
- simple intent detection
- synonym mapping
- regex-based filter extraction
- join resolution
- SQL template generation

## Supported tables
- `Student`
- `Teacher`
- `Departments`

## Supported example queries
- `show all students`
- `show all teachers in computer science department`
- `count teachers in mathematics department`
- `show students older than 20`
- `show top 2 teachers in computer science department`
- `count students by department`

## Current limitations
This is a starter project, not a full natural language engine. It currently supports a controlled subset of English patterns.

## Prerequisites
- Java 17+
- Maven 3.9+
- SQL Server running locally or reachable from your machine

## Database setup
Use `src/main/resources/schema-sample.sql` to create a sample database.

Then update `src/main/resources/application.yml` with your SQL Server connection values.

## Run
```bash
mvn spring-boot:run
```

## API
### Endpoint
```http
POST /api/nlp-query
Content-Type: application/json
```

### Sample request
```json
{
  "question": "show all teachers in computer science department"
}
```

### Sample response
```json
{
  "question": "show all teachers in computer science department",
  "normalizedQuestion": "show all teachers in computer science department",
  "detectedIntent": "LIST",
  "baseTable": "Teacher",
  "sql": "SELECT TOP 100 t.* FROM Teacher t JOIN Departments d ON t.department_id = d.id WHERE d.department_name = ?",
  "params": ["computer science"],
  "rows": [
    {
      "id": 1,
      "name": "Mr Smith",
      "subject": "Algorithms",
      "age": 40,
      "department_id": 2
    }
  ]
}
```

## Notes
- Department matching is exact. If your DB stores `Computer Science`, you should either normalize data or change the SQL builder to use `LOWER(...)` on both sides.
- The parser currently assumes simple schema relationships:
  - `Student.department_id -> Departments.id`
  - `Teacher.department_id -> Departments.id`
- For broader coverage, you can add more regex rules, synonyms, and SQL templates.

## Suggested next improvements
- Add case-insensitive matching with `LOWER(column) = LOWER(?)`
- Add `between`, `not equal`, and multiple filters joined with `and`
- Add sorting support like `order by age desc`
- Add schema-driven table/column metadata instead of fixed dictionaries
- Add unit tests for parser rules
