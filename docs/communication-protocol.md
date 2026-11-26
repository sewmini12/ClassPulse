# Communication Protocol

ClassPulse uses a simple **newline-delimited JSON** protocol over TCP (and TLS).

## Message Framing

- Every message is serialized as a single-line JSON object ending with `\n` (`0x0A`).
- **Important**: A single TCP `read()` call is **not** guaranteed to return one complete message. It may return half a message or multiple messages together. Both client and server must buffer incoming bytes and split on `\n`.

## Message Structure

Defined in `com.classpulse.common.protocol.Message`:

```json
{
  "type": "MESSAGE_TYPE",
  "requestId": "req-123",
  "payload": "..."
}
```

## Message Types

| MessageType | Direction | Description |
| :--- | :--- | :--- |
| `LOGIN` | Client -> Server | Authenticate/register a user with username and role. |
| `CREATE_CLASSROOM` | Lecturer -> Server | Create a new classroom and get a classroom code. |
| `JOIN_CLASSROOM` | Student -> Server | Join an existing classroom using its code. |
| `JOIN_SUCCESS` | Server -> Student | Confirm the student joined the classroom. |
| `CREATE_POLL` | Lecturer -> Server | Create a new multiple-choice poll. |
| `NEW_POLL` | Server -> Students | Broadcast a new poll to classroom members. |
| `SUBMIT_ANSWER` | Student -> Server | Submit a selected option for a poll. |
| `POLL_RESULTS` | Server -> Clients | Broadcast updated vote counts for a poll. |
| `ANNOUNCEMENT` | Server -> Clients | Broadcast a text announcement (e.g., via multicast). |
| `LEAVE_CLASSROOM` | Client -> Server | Leave the current classroom. |
| `ERROR` | Server -> Client | Report an invalid request or error condition. |

## Example Messages

### 1. Login Request
```json
{"type":"LOGIN","requestId":"1","payload":"{\"username\":\"alice\",\"role\":\"LECTURER\"}"}
```

### 2. Create Classroom Request
```json
{"type":"CREATE_CLASSROOM","requestId":"2","payload":"{\"title\":\"Network Programming\"}"}
```

### 3. Join Classroom Request & Response
Request:
```json
{"type":"JOIN_CLASSROOM","requestId":"3","payload":"{\"classroomCode\":\"CS301\"}"}
```
Response:
```json
{"type":"JOIN_SUCCESS","requestId":"3","payload":"{\"classroomCode\":\"CS301\",\"title\":\"Network Programming\"}"}
```

### 4. Error Response
```json
{"type":"ERROR","requestId":"3","payload":"{\"message\":\"Classroom not found\"}"}
```
