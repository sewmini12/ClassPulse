# Team Responsibilities

Each of the five team members is responsible for one core networking concept. Below is the breakdown of packages, main classes, and expected individual demonstrations.

---

## Member 1: Java NIO Central Server

- **Packages**: `com.classpulse.server.nio`
- **Main Classes**:
  - `NioServer.java` (Selector loop, `ServerSocketChannel`, non-blocking `SocketChannel` read/write)
  - `ConnectionBuffer.java` (Per-client `ByteBuffer` handling to assemble complete newline-delimited messages)
- **Individual Demonstration**:
  - Start the NIO server and show multiple clients connecting simultaneously on a single selector thread without blocking.
  - Demonstrate partial TCP read handling (buffering until `\n`).

---

## Member 2: TCP Classroom and Polling Functionality

- **Packages**: `com.classpulse.server.tcp`, `com.classpulse.server.classroom`, `com.classpulse.server.poll`, `com.classpulse.client.network`, `com.classpulse.client.lecturer`, `com.classpulse.client.student`
- **Main Classes**:
  - `ClassroomManager.java`, `PollManager.java`, `MessageRouter.java`
  - `TcpClient.java`, `LecturerCli.java`, `StudentCli.java`
- **Individual Demonstration**:
  - Lecturer creates a classroom and a poll.
  - Student joins with the classroom code, receives the poll, submits an answer, and sees live `POLL_RESULTS`.

---

## Member 3: UDP Heartbeat and Multicast Announcements

- **Packages**: `com.classpulse.server.udp`, `com.classpulse.server.multicast`, `com.classpulse.client.network`
- **Main Classes**:
  - `HeartbeatServer.java` (UDP `DatagramSocket` receiving periodic client pings)
  - `HeartbeatClient.java` (UDP sender)
  - `MulticastAnnouncer.java` (`MulticastSocket` / `DatagramChannel` broadcasting announcements)
  - `MulticastListener.java` (Client-side multicast receiver)
- **Individual Demonstration**:
  - Show clients sending UDP heartbeats and the server detecting when a client disconnects/times out.
  - Broadcast an `ANNOUNCEMENT` from the server and show all joined clients receiving it via multicast.

---

## Member 4: Multithreading and Concurrent Request Handling

- **Packages**: `com.classpulse.server.concurrency`
- **Main Classes**:
  - `RequestExecutor.java` (`ExecutorService` / thread pool for processing incoming `Message` tasks)
  - `ConcurrentPollStore.java` (Thread-safe vote counting using `ConcurrentHashMap` / `AtomicInteger`)
- **Individual Demonstration**:
  - Simulate multiple students submitting answers concurrently and show thread-safe vote tallying without race conditions.

---

## Member 5: JSSE / TLS Security

- **Packages**: `com.classpulse.server.security`, `com.classpulse.client.network`
- **Main Classes**:
  - `TlsContextFactory.java` (Loads `SSLContext` with keystore/truststore)
  - `TlsServerSocketHelper.java` / `TlsClientSocketHelper.java` (Wraps connections with `SSLSocket` or `SSLEngine`)
- **Individual Demonstration**:
  - Generate a self-signed keystore/truststore using `keytool`.
  - Show encrypted client-server communication over TLS and verify that plain-text connections are rejected.
