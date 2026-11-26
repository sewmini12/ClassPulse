# Setup Guide

Follow these steps to set up ClassPulse on your machine.

## Prerequisites

- **Java Development Kit (JDK) 21**
- **Apache Maven 3.8+**
- **Git**
- **IntelliJ IDEA** (or Eclipse / VS Code with Java extensions)

## 1. Clone the Repository

```bash
git clone <repository-url>
cd ClassPulse
```

## 2. Build with Maven

Run the following command in the `ClassPulse/` root directory:

```bash
mvn clean install
```

This compiles `common`, `server`, and `client`, and verifies that all modules are wired correctly.

## 3. Open in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Click **File -> Open...** and select the `ClassPulse/pom.xml` file.
3. Choose **Open as Project**.
4. IntelliJ will automatically import the three Maven modules (`common`, `server`, `client`).
5. Verify that **Project SDK** is set to **Java 21** under **File -> Project Structure -> Project**.

## 4. Running the Placeholder Entry Points

- **Server**: Run `com.classpulse.server.MainServer`
- **Client**: Run `com.classpulse.client.Main`
