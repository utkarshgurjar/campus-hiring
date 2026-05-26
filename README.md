# Bajaj BFHL Campus Hiring REST API

A highly optimized, production-ready Java 17+ Spring Boot REST API project designed for campus hiring assessments. It processes data arrays, segregates numerical values by parity, extracts alphabetical strings, manages special characters, and implements custom mathematical operations and string mutations.

---

## 🌟 Features

- **Layered Architecture**: Organized with DTO patterns, Service Interface/Implementation split, Utility helpers, Config modules, and Global Exception handlers.
- **Dynamic User Credentials**: Dynamically configures the response `user_id`, `email`, and `roll_number` through properties, completely decoupled from source code logic.
- **Robust Exception Handling**: Custom validation rules, type mismatches, and parsing exceptions are gracefully handled returning standard JSON schemas.
- **Swagger / OpenAPI Documentation**: Automated documentation layout with interactive Swagger UI endpoints.
- **Full Test Suite**: High test-coverage with robust service mock tests, controller routing validation, and extensive boundary edge cases.
- **Deployment Ready**: Standard Maven tooling with seamless configurations for Render, Railway, and other cloud providers.

---

## 🏗️ Project Architecture Directory Structure

```
c:\Users\ASUS\OneDrive\Desktop\Bajaj Api test\
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── campus/
    │   │           └── hiring/
    │   │               ├── CampusHiringApplication.java
    │   │               ├── config/
    │   │               │   └── OpenApiConfig.java
    │   │               ├── controller/
    │   │               │   └── BfhlController.java
    │   │               ├── dto/
    │   │               │   ├── request/
    │   │               │   │   └── BfhlRequest.java
    │   │               │   └── response/
    │   │               │       ├── BfhlResponse.java
    │   │               │       └── ErrorResponse.java
    │   │               ├── exception/
    │   │               │   ├── GlobalExceptionHandler.java
    │   │               │   └── InvalidInputException.java
    │   │               ├── service/
    │   │               │   ├── BfhlService.java
    │   │               │   └── impl/
    │   │               │       └── BfhlServiceImpl.java
    │   │               └── util/
    │   │                   └── InputProcessorUtil.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/
            └── com/
                └── campus/
                    └── hiring/
                        ├── controller/
                        │   └── BfhlControllerTest.java
                        └── service/
                            └── BfhlServiceImplTest.java
```

---

## 🚀 Getting Started & Local Setup

### Prerequisites

- **Java**: JDK 17 or higher.
- **Maven**: Version 3.8+ (or use standard wrapper if available, otherwise standard global `mvn`).

### Step 1: Clone or Navigate to the Directory
Make sure your terminal is navigated to the project folder containing the `pom.xml` file:
```bash
cd "c:\Users\ASUS\OneDrive\Desktop\Bajaj Api test"
```

### Step 2: Build the Application
Compile the code and packages:
```bash
mvn clean install
```

### Step 3: Run the Automated Tests
Verify that all unit tests and edge cases execute flawlessly:
```bash
mvn test
```

### Step 4: Run the Application Locally
Launch the embedded Tomcat server on port `8080`:
```bash
mvn spring-boot:run
```
Once started, the application will be running at `http://localhost:8080`.

---

## 📖 API Documentation

Once the server is running locally, access the interactive OpenAPI/Swagger Documentation:
- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **JSON API Docs**: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

---

### 1. POST Endpoint: `/bfhl`

Categorizes an input array of strings into odd numbers, even numbers, alphabets, and special characters. Calculates sum of numbers and generates custom mutation string.

- **URL**: `/bfhl`
- **Method**: `POST`
- **Headers**: `Content-Type: application/json`

#### Sample Request Payload
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

#### Sample Response Payload (200 OK)
```json
{
  "is_success": true,
  "user_id": "utkarsh_pratap_singh_gurjar_07072002",
  "email": "utkarshpratap231041@acropolis.in",
  "roll_number": "0827CI231142",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

---

### 2. GET Endpoint: `/bfhl`

Retrieves the operation code representing a status check for the API.

- **URL**: `/bfhl`
- **Method**: `GET`

#### Sample Response Payload (200 OK)
```json
{
  "operation_code": 1
}
```

---

## ⚙️ Global Properties Configuration

You can override the default user metadata without changing the source code. Simply edit the property keys inside `src/main/resources/application.properties`:

```properties
app.bfhl.user.fullname=utkarsh_pratap_singh_gurjar
app.bfhl.user.dob=07072002
app.bfhl.user.email=utkarshpratap231041@acropolis.in
app.bfhl.user.rollnumber=0827CI231142
```

---

## ☁️ Cloud Deployment Guidelines

This Spring Boot application compiles into a single executable FAT JAR, making it compatible with all major cloud platforms.

### Option A: Railway Deployment (Recommended)
1. Sign in to [Railway.app](https://railway.app/).
2. Click **New Project** -> **Deploy from GitHub repo** or upload directory.
3. Select this repository.
4. Add the following **Environment Variables** (Optional, to customize metadata):
   - `APP_BFHL_USER_FULLNAME` = `your_lowercase_name`
   - `APP_BFHL_USER_DOB` = `ddmmyyyy`
   - `APP_BFHL_USER_EMAIL` = `your_email@domain.com`
   - `APP_BFHL_USER_ROLLNUMBER` = `your_roll_number`
5. Railway will automatically detect the `pom.xml`, build the JAR, and provision it onto a public domain.

### Option B: Render Deployment
1. Sign in to [Render.com](https://render.com/).
2. Create a new **Web Service** and link your Git repository.
3. Configure the following settings:
   - **Environment**: `Docker` or `Java`
   - **Build Command**: `mvn clean package -DskipTests`
   - **Start Command**: `java -jar target/hiring-api-1.0.0.jar`
4. Set the **Environment Variable** `PORT` to `8080`.
5. Render will build and deploy the web service automatically.
