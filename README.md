---

## 📡 API Reference

### `POST /webhook`

Receives an incoming message and returns an automated reply.

**Request Body:**
```json
{
  "sender": "user123",
  "message": "hi"
}
```

**Response Body:**
```json
{
  "sender": "user123",
  "reply": "Hello!",
  "status": "success"
}
```

**Supported Messages:**

| Input   | Reply                                  |
|---------|----------------------------------------|
| `hi`    | Hello!                                 |
| `bye`   | Goodbye!                               |
| *(other)* | Only 'Hi' and 'Bye' are supported.  |

---

## ⚙️ Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+

### Run Locally

```bash
# Clone the repository
git clone https://github.com/your-username/whatsapp-chatbot.git
cd whatsapp-chatbot

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The server starts at `http://localhost:8080`.

### Test the Endpoint

```bash
curl -X POST http://localhost:8080/webhook \
  -H "Content-Type: application/json" \
  -d '{"sender": "saif", "message": "hi"}'
```

---

## 🔧 Configuration

Default configuration lives in `src/main/resources/application.properties`. You can override the port or add custom properties there:

```properties
server.port=8080
```

---

## 🗺️ Roadmap

- [ ] Integrate with WhatsApp Business API (Meta)
- [ ] Add NLP/AI-powered response engine
- [ ] Persistent conversation history (database)
- [ ] Multi-language support
- [ ] Rate limiting & input validation

---

## 🤝 Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss what you'd like to change.

## 👤 Author

**MD Saif Ahmad**  
[GitHub](https://github.com/saifahmad01) · [LinkedIn](https://www.linkedin.com/in/saif-ahmad8018/)
