# Architecture

ClassPulse is structured as a Maven multi-module project with three modules: `common`, `server`, and `client`.

## Module Relationships

- **`common`**: Contains shared data models (`User`, `Classroom`, `Poll`, `Answer`) and protocol definitions (`Message`, `MessageType`). Both `server` and `client` depend on `common` so they speak the exact same protocol.
- **`server`**: Hosts the central Java NIO server, TCP classroom/poll handlers, UDP heartbeat listener, multicast announcer, multithreaded request processor, and JSSE/TLS security layer.
- **`client`**: Hosts the console client for Lecturers and Students, along with client-side networking (TCP/TLS connection, UDP heartbeat sender, multicast listener).

## Architecture Diagram

```mermaid
flowchart LR
    subgraph ClientModule["client module"]
        LC["Lecturer / Student CLI"]
        CN["Client Network (TCP/TLS, UDP, Multicast)"]
        LC --> CN
    end

    subgraph CommonModule["common module"]
        M["Message & MessageType"]
        DM["User, Classroom, Poll, Answer"]
    end

    subgraph ServerModule["server module"]
        NIO["Java NIO Selector / TLS"]
        POOL["Thread Pool (Concurrency)"]
        HANDLERS["Classroom & Poll Handlers"]
        UDP["UDP Heartbeat & Multicast"]
        NIO --> POOL --> HANDLERS
    end

    CN <-->|"Newline-delimited JSON (TCP/TLS)"| NIO
    CN -->|"Heartbeat (UDP)"| UDP
    UDP -->|"Announcements (Multicast)"| CN

    ClientModule -.->|"depends on"| CommonModule
    ServerModule -.->|"depends on"| CommonModule
```
