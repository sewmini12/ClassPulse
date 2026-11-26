# ClassPulse

ClassPulse is a simple real-time classroom polling application built as a university Java Network Programming assignment.

A lecturer can create a classroom, students can join using a classroom code, the lecturer can launch multiple-choice polls, students can submit answers, and the server can broadcast live results and announcements.

## Technologies

- **Java 21**
- **Maven** (multi-module project)
- **Java NIO** (non-blocking I/O server)
- **TCP Sockets** (reliable classroom & polling communication)
- **UDP** (lightweight heartbeat)
- **Java Multicast** (classroom announcements)
- **Java Multithreading** (concurrent request handling)
- **JSSE / TLS** (secure communication)
- **Git & GitHub**

## Project Structure

```text
ClassPulse/
├── pom.xml                  # Parent Maven POM
├── README.md
├── .gitignore
├── common/                  # Shared models and protocol definitions
├── server/                  # Server application & networking modules
├── client/                  # Client CLI (Lecturer & Student)
└── docs/                    # Project & protocol documentation
```

## Building the Project

Make sure you have **Java 21** and **Maven 3.8+** installed.

From the `ClassPulse/` directory, run:

```bash
mvn clean install
```

## Documentation

- [Project Overview](docs/project-overview.md)
- [Architecture](docs/architecture.md)
- [Team Responsibilities](docs/team-responsibilities.md)
- [Communication Protocol](docs/communication-protocol.md)
- [Setup Guide](docs/setup-guide.md)
