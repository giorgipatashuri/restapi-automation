# REST API test automation

Integration tests call a mock API on `http://localhost:8080` (WireMock).

## Prerequisites

- JDK 21
- Maven
- Docker

## Run tests

1. From the **project root** (where this `README.md` and `mocks/` live), start WireMock:

   ```bash
   docker run --rm -d --name wiremock-api-mock -p 8080:8080 -v ${PWD}/mocks:/home/wiremock wiremock/wiremock:2.35.0
   ```

   On **Windows PowerShell** (from project root):

   ```powershell
   docker run --rm -d --name wiremock-api-mock -p 8080:8080 -v "${PWD}/mocks:/home/wiremock" wiremock/wiremock:2.35.0
   ```

2. Run the TestNG suite:

   ```bash
   mvn test
   ```

3. Stop WireMock when finished:

   ```bash
   docker stop wiremock-api-mock
   ```

`mvn test` uses `testng.xml` via Surefire. Test results are written to `test_results.db` in the working directory.
