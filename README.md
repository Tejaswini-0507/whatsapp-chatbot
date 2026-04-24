# WhatsApp Chatbot Backend

This project is a simple WhatsApp chatbot backend simulation built using Spring Boot. It exposes a REST API that accepts JSON messages and returns predefined responses.

---

## Features

* REST API endpoint: `/api/webhook`
* Accepts JSON input
* Returns predefined replies (Hi → Hello, Bye → Goodbye)
* Logs all incoming messages
* Follows clean architecture:

  * Controller layer
  * Service layer
  * DTO (Data Transfer Objects)

---

## API Usage

### Endpoint

POST `/api/webhook`

### Request Body

```json
{
  "message": "hi"
}
```

### Response

```json
{
  "reply": "Hello"
}
```

---

## Project Structure

```
src/
 └── main/
     └── java/
         └── com.example.whatsappBot/
             ├── controller/
             ├── service/
             └── dto/
```

---

## Tech Stack

* Java
* Spring Boot
* REST API

---

## How to Run Locally

1. Clone the repository
2. Open the project in IntelliJ IDEA or any Java IDE
3. Run `WhatsappBotApplication.java`
4. The application will start on:

```
http://localhost:8081
```

---

## Testing the API

You can test the API using Apidog or Postman.

* Method: POST
* URL: `http://localhost:8081/api/webhook`
* Body:

```json
{
  "message": "hi"
}
```

---

## Screenshots

Screenshots demonstrating API testing, console logs, and project structure are available in the `screenshots` folder.

---

## Deployment (Optional)

The application can be deployed on platforms like Render for public access.

---

## Author

Tejaswini
