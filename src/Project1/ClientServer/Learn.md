# Java TCP Client-Server Chat Application

A lightweight, console-based two-way communication system built in Java using standard TCP sockets (`java.net`). This project demonstrates fundamental Computer Networks (CN) principles, connection-oriented socket programming, and buffered I/O stream handling without external dependencies.

---

## Architecture & Workflow

The application follows a classic **Client-Server Request-Response Architecture** over **TCP/IP**:

1. **Server Initialization:** `Server` binds to a specific local port (`5050`) via `ServerSocket` and blocks while listening for incoming connection requests.
2. **TCP 3-Way Handshake:** `Client` initiates a connection to the server's loopback IP (`127.0.0.1`) and port (`5050`) using `Socket`.
3. **Stream Establishment:** Once `serverSocket.accept()` succeeds, both endpoints wrap their underlying byte streams (`InputStream` / `OutputStream`) in character-based buffered readers and auto-flushing writers.
4. **Full-Duplex Message Loop:**
   * The client reads user input from standard input (`System.in`) and transmits it over the socket.
   * The server reads the incoming line, transforms the text to uppercase, and sends a confirmation response back.
5. **Graceful Termination:** Typing `exit` triggers a closing handshake (`GoodBye..`), breaks the read loops, and releases all socket and stream resources via `try-with-resources`.

---

## Core Computer Networks (CN) Concepts

* **Loopback Address (`127.0.0.1`):** Routes network traffic back to the local host machine, enabling client-server testing without external network hardware.
* **Port Number (`5050`):** Acts as a logical endpoint identifier so the operating system can route incoming TCP segments to the specific Java server process.
* **TCP (Transmission Control Protocol):** Provides a reliable, ordered, and error-checked byte stream between the client and server, ensuring no messages are dropped or reordered during transmission.
* **Blocking I/O:** Methods like `serverSocket.accept()` and `BufferedReader.readLine()` suspend thread execution until a connection request or newline-terminated message arrives on the socket.

---

## Java Standard Libraries Used

| Class / Package | Role in Project |
| :--- | :--- |
| **`java.net.ServerSocket`** | Listens passively on port `5050` on the server side and accepts incoming client connections. |
| **`java.net.Socket`** | Represents the active bidirectional TCP connection endpoint on both the client and server. |
| **`java.io.BufferedReader`** | Wraps `InputStreamReader` to efficiently read incoming character streams line-by-line (`readLine()`). |
| **`java.io.PrintWriter`** | Wraps `OutputStream` with `autoFlush = true` to immediately transmit text lines over the network without manual buffer flushing. |
| **`java.util.Scanner`** | Captures interactive user messages from the client's terminal console. |

---

## Project Structure

```text
Projects/
└── Project1/
    └── ClientServer/
        ├── Client.java      # Initiates TCP connection and sends console input
        ├── Server.java      # Listens on port 5050, processes messages, and replies
        └── README.md        # Project documentation