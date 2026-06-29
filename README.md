# 🚀 Rest Assured API Automation Testing Framework

A complete **REST Assured API Automation Framework** built using **Java, TestNG, Maven, and Jackson**. This project demonstrates API automation concepts from beginner to advanced level, including CRUD operations, JSON serialization/deserialization, POJO classes, schema validation, authentication, headers, query parameters, and more.

---

## 📌 Tech Stack

* Java 11
* REST Assured
* TestNG
* Maven
* Jackson Databind
* JSON Simple
* Hamcrest
* JSON Schema Validator

---

# 📂 Project Structure

```
RestAssuredAPITesting
│
├── src/test/java
│   ├── Session01 - Session31
│   ├── POJO Classes
│   ├── Utilities
│   └── Test Classes
│
├── src/test/resources
│   ├── config.properties
│   └── JSON Schema Files
│
├── pom.xml
└── README.md
```

---

# ✨ Features Covered

## ✅ REST API CRUD Operations

* GET Request
* POST Request
* PUT Request
* PATCH Request
* DELETE Request

---

## ✅ Request Building

* Base URI
* Base Path
* Query Parameters
* Path Parameters
* Headers
* Cookies
* Authentication
* Content Type

---

## ✅ Response Validation

* Status Code Validation
* Headers Validation
* Response Body Validation
* JSON Path
* XML Path
* Hamcrest Matchers

---

## ✅ JSON Payload Creation

Different ways to create request payloads:

* HashMap
* JSONObject
* JSONArray
* List
* Map
* POJO Classes

---

## ✅ Serialization

Convert Java Objects into JSON using Jackson ObjectMapper.

Example:

```java
ObjectMapper mapper = new ObjectMapper();

String json =
mapper.writerWithDefaultPrettyPrinter()
.writeValueAsString(employee);
```

---

## ✅ Deserialization

Convert JSON into Java Objects.

```java
Employee employee =
mapper.readValue(json, Employee.class);
```

---

## ✅ Nested JSON Objects

Implemented serialization/deserialization for:

* Nested Objects
* Nested Arrays
* Complex JSON Objects
* Arrays of POJO Objects

---

## ✅ JSON Schema Validation

Schema validation using

```
JsonSchemaValidator
```

---

## ✅ Request Specification

Reusable Request Specification implementation.

---

## ✅ Response Specification

Reusable Response Specification implementation.

---

## ✅ Config File Support

Externalized configuration using

```
config.properties
```

Example

```
baseUrl=https://reqres.in
apiKey=YOUR_API_KEY
```

---

## ✅ Utility Classes

* Config Reader
* Common Methods
* Request Reusability

---

## 🌐 APIs Used

* ReqRes API
* Restful Booker API
* HTTPBin
* Mocky

---

# 📚 Topics Covered

✔ REST Assured Basics

✔ GET API

✔ POST API

✔ PUT API

✔ PATCH API

✔ DELETE API

✔ Headers

✔ Query Parameters

✔ Path Parameters

✔ Cookies

✔ Authentication

✔ Request Specification

✔ Response Specification

✔ JSON Parsing

✔ XML Parsing

✔ Serialization

✔ Deserialization

✔ POJO Classes

✔ Nested JSON

✔ Complex JSON

✔ JSON Arrays

✔ JSON Objects

✔ Schema Validation

✔ TestNG Assertions

✔ Hamcrest Matchers

---

# ▶️ Running the Project

Clone the repository

```
git clone https://github.com/KunalB96/Rest-Assured-API-Automation-Testing.git
```

Open the project in Eclipse or IntelliJ.

Update Maven dependencies.

Run any TestNG test class.

---

# 📦 Maven Dependencies

* Rest Assured
* TestNG
* Jackson Databind
* JSON Simple
* Hamcrest
* JSON Schema Validator

---

# 📸 Sample API Flow

```
Create User
      ↓
Validate Status Code
      ↓
Validate Response Body
      ↓
Deserialize Response
      ↓
Update User
      ↓
Delete User
```

---

# 👨‍💻 Author

**Kunal Bhavasar**

QA Automation Engineer

### Skills

* Selenium WebDriver
* Playwright
* REST Assured
* API Automation
* Java
* TestNG
* Maven
* Jenkins
* Git & GitHub

---

## ⭐ If you found this project useful, consider giving it a Star.
