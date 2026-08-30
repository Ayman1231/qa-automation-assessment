# QC Automation Assessment

Two independent Maven projects covering UI and API test automation.

---

## Prerequisites

- Java 11+
- Maven 3.6+
- Google Chrome (for GUI tests)

---

## GUI Automation

Tests run against [https://the-internet.herokuapp.com](https://the-internet.herokuapp.com).

**Test cases:**
1. File Upload — uploads a sample image and verifies the filename is shown on the confirmation page
2. Dynamic Loading — triggers Example 2, waits for the loader to finish, and asserts "Hello World!" is displayed

**Configuration** is in `gui-automation/src/test/resources/config.properties`.  
To switch browsers, change `browser=chrome` to `browser=firefox`.  
To use a different upload file, update the `upload.file` path (relative to the project root).

**Run:**
```bash
cd gui-automation
mvn test
```

---

## API Automation

Tests run against the [FakeRESTApi](https://fakerestapi.azurewebsites.net) bookstore.

**Test cases:**
1. `GET /api/v1/Books` — verifies the response is 200 and returns a non-empty list
2. `POST /api/v1/Books` — creates a book and validates the response body matches the sent payload
3. `GET /api/v1/Books/99999` — verifies a non-existent ID returns 404

> FakeRESTApi simulates write operations without persisting data. The POST/PUT/DELETE tests validate the API response only, not subsequent state.

**Configuration** is in `api-automation/src/test/resources/config.properties`.

**Run:**
```bash
cd api-automation
mvn test
```
