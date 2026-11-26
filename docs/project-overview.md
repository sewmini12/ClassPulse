# Project Overview

ClassPulse is a lightweight, console-based real-time classroom polling system designed for a five-member Java Network Programming assignment.

## Core Workflow

1. **Server Startup**: The server starts and listens for incoming client connections, UDP heartbeats, and prepares multicast announcements.
2. **Login**: A user connects to the server and logs in as either a `LECTURER` or a `STUDENT`.
3. **Classroom Creation & Joining**:
   - The lecturer sends a `CREATE_CLASSROOM` request and receives a unique classroom code.
   - Students send a `JOIN_CLASSROOM` request with that code and receive `JOIN_SUCCESS`.
4. **Polling**:
   - The lecturer sends `CREATE_POLL` with a question and multiple-choice options.
   - The server broadcasts `NEW_POLL` to all students in the classroom.
   - Students submit their choices using `SUBMIT_ANSWER`.
   - The server tallies the votes and broadcasts `POLL_RESULTS`.
5. **Announcements & Heartbeats**:
   - The server/lecturer can send `ANNOUNCEMENT` messages over multicast.
   - Clients periodically send UDP heartbeats so the server knows which clients are still active.
6. **Leaving**: Students or lecturers can send `LEAVE_CLASSROOM` when finished.
