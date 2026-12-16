# 💬 Java TCP Client-Server Chat

A simple console chat app built in **pure Java** using TCP sockets. No libraries, no frameworks. Just `java.net` and `java.io`.

Built to understand how two programs talk to each other over a network (Computer Networks project).

---

## ✨ What does it do?

1. You start a **Server**. It waits for someone to connect.
2. You start a **Client**. It connects to the server.
3. You type a message in the client.
4. The server receives it, turns it into **UPPERCASE**, and sends it back.
5. Type `exit` to close the connection.

```
 ┌──────────┐   "hello network"     ┌──────────┐
 │  Client  │ ────────────────────► │  Server  │
 │          │ ◄──────────────────── │          │
 └──────────┘   "HELLO NETWORK"     └──────────┘
        TCP connection (127.0.0.1 : 5050)
```

---

## 🚀 Quick Start

**You need:** Java JDK 8 or higher.

Open **two terminals** in the `Projects/` folder (the parent of `Project1`).

**Step 1: Compile**

```bash
javac Project1/ClientServer/*.java
```

**Step 2: Start the server (Terminal 1)**, always start this first

```bash
java Project1.ClientServer.Server
```

You will see:

```
Server Started .. Waiting for Client..
```

**Step 3: Start the client (Terminal 2)**

```bash
java Project1.ClientServer.Client
```

You will see:

```
Connected to server at 127.0.0.1 : port 5050
Enter message (for exit) type exit:
```

---

## 🧪 Sample Session

**Client terminal**

```
Enter message (for exit) type exit:
hello network
Server Received: HELLO NETWORK
Enter message (for exit) type exit:
exit
GoodBye..
```

**Server terminal**

```
Client is Connected: /127.0.0.1
Client says: hello network
Client says: exit
Connection closed ...
```

---

## 🔍 How It Works

| Step | What happens | Where in Java |
| :-- | :-- | :-- |
| 1 | Server opens port `5050` and waits | `ServerSocket` + `accept()` |
| 2 | Client connects (TCP 3-way handshake) | `new Socket("127.0.0.1", 5050)` |
| 3 | Both sides wrap their streams for easy text reading and writing | `BufferedReader`, `PrintWriter` |
| 4 | Client sends a line, server replies | `println()` and `readLine()` |
| 5 | Client types `exit`, both sides close | `try-with-resources` |

---

## 🧩 Key Code Snippets

> Simplified versions that show the core idea. Your actual files may have slightly different messages.

### Server: listen, accept, reply

```java
try (ServerSocket serverSocket = new ServerSocket(5050)) {
    System.out.println("Server Started .. Waiting for Client..");

    try (Socket socket = serverSocket.accept();   // blocks until a client connects
         BufferedReader in = new BufferedReader(
                 new InputStreamReader(socket.getInputStream()));
         PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) { // true = autoFlush

        System.out.println("Client is Connected: " + socket.getInetAddress());

        String line;
        while ((line = in.readLine()) != null) {          // null = client disconnected
            System.out.println("Client says: " + line);
            if (line.equalsIgnoreCase("exit")) break;
            out.println("Server Received: " + line.toUpperCase());
        }
    }
    System.out.println("Connection closed ...");
}
```

### Client: connect, send, read the reply

```java
try (Socket socket = new Socket("127.0.0.1", 5050);
     BufferedReader in = new BufferedReader(
             new InputStreamReader(socket.getInputStream()));
     PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
     Scanner sc = new Scanner(System.in)) {

    System.out.println("Connected to server at 127.0.0.1 : port 5050");

    while (true) {
        System.out.println("Enter message (for exit) type exit:");
        String msg = sc.nextLine();
        out.println(msg);                       // send to server

        if (msg.equalsIgnoreCase("exit")) {
            System.out.println("GoodBye..");
            break;
        }
        System.out.println(in.readLine());      // wait for the server's reply
    }
}
```

### Handling errors (recommended)

```java
try {
    // ... socket code from above ...
} catch (ConnectException e) {
    System.err.println("Server is not running. Start the server first.");
} catch (BindException e) {
    System.err.println("Port 5050 is already in use.");
} catch (SocketException e) {
    System.err.println("Connection lost: " + e.getMessage());
} catch (IOException e) {
    System.err.println("I/O error: " + e.getMessage());
}
```

---

## 📚 Computer Networks Concepts Used

| Concept | Simple explanation |
| :-- | :-- |
| **TCP** | A reliable connection. Messages arrive in order and nothing is lost. |
| **Port (`5050`)** | Like a door number. It tells the OS which program should get the data. |
| **Loopback (`127.0.0.1`)** | Means "this same computer". Lets you test without a real network. |
| **Blocking I/O** | `accept()` and `readLine()` pause the program until something arrives. |

---

## 🧰 Java Classes Used

| Class | Why we use it |
| :-- | :-- |
| `ServerSocket` | Server side. Listens on port 5050 for clients. |
| `Socket` | One end of the connection (used by both client and server). |
| `BufferedReader` | Reads incoming text one line at a time. |
| `PrintWriter` | Sends text. `autoFlush = true` sends immediately. |
| `Scanner` | Reads what you type in the client console. |

---

## 📁 Project Structure

```text
Projects/
└── Project1/
    └── ClientServer/
        ├── Client.java    # Connects to server, sends your messages
        ├── Server.java    # Listens on 5050, converts to uppercase, replies
        └── README.md      # You are here
```

---

## 🧠 Design Notes

- **Why `autoFlush = true`?** Network streams hold data in a buffer. Without auto-flush, the message never leaves your computer, and both sides wait forever for each other (a deadlock).
- **Why `try-with-resources`?** It automatically closes sockets and streams, so the port is freed even if an error happens.
- **Current limitation:** The server handles **one client at a time**, and the chat is turn-based (client sends, server replies).

---

## ⚠️ Edge Cases & Platform Notes

### 🌐 Loopback addresses (`127.0.0.1` vs `127.0.0.11`)

The whole range `127.0.0.0/8` is reserved for loopback, but **operating systems treat it differently**:

| OS | `127.0.0.1` | Other `127.x.x.x` (e.g. `127.0.0.11`) |
| :-- | :-- | :-- |
| **Linux** | ✅ Works | ✅ Works out of the box (the whole `127.0.0.0/8` block is loopback) |
| **Windows** | ✅ Works | ✅ Usually works |
| **macOS** | ✅ Works | ❌ Fails by default. Add an alias first: `sudo ifconfig lo0 alias 127.0.0.11 up` |

**Rule of thumb:** always use `127.0.0.1` in this project. It works everywhere.

Also remember: if the server is bound to a specific address, the client must use that exact address.

```java
// Listens on ALL local addresses, so any 127.x.x.x works (where the OS allows it)
new ServerSocket(5050);

// Listens ONLY on 127.0.0.1, so connecting to 127.0.0.11 will be refused
new ServerSocket(5050, 50, InetAddress.getByName("127.0.0.1"));
```

### 🔌 Connection edge cases

| Situation | What happens | How to handle it |
| :-- | :-- | :-- |
| **Client starts before server** | `ConnectException: Connection refused` | Start the server first, or catch the exception and show a friendly message. |
| **Port 5050 already in use** | `BindException: Address already in use` | Close the other program or pick a different port in both files. |
| **Client closes abruptly** (Ctrl+C, window closed) | `readLine()` returns `null`, or `SocketException: Connection reset` | Loop with `while ((line = in.readLine()) != null)` and catch `SocketException`. |
| **Server stops while client is connected** | Client gets `null` from `readLine()` or a `SocketException` | Check for `null` and exit gracefully. |
| **Second client connects** | It **waits** in the OS backlog until the first client leaves | Use one thread per client (see Future Improvements). |
| **Server restarted right away** | Port may stay busy for a short time (`TIME_WAIT`) | Wait a few seconds, or call `serverSocket.setReuseAddress(true)` before binding. |

### ⌨️ Input edge cases

| Input | Behaviour | Tip |
| :-- | :-- | :-- |
| `exit`, `EXIT`, `Exit` | Only works for all cases if you use `equalsIgnoreCase("exit")` | Use `equalsIgnoreCase`, not `equals`. |
| ` exit ` (extra spaces) | Will not match `exit` | Call `.trim()` on the input. |
| Empty message (just Enter) | Sends an empty line; the server replies with an empty uppercase message | Skip empty input: `if (msg.isBlank()) continue;` |
| Non-English text or emoji | May show as `?` if the charset differs | Use `new InputStreamReader(in, StandardCharsets.UTF_8)` on both sides. |

### 🖥️ Environment edge cases

| Environment | Problem | Fix |
| :-- | :-- | :-- |
| **`localhost` instead of `127.0.0.1`** | May resolve to IPv6 `::1`, while the server listens on IPv4 only | Use `127.0.0.1`, or run with `-Djava.net.preferIPv4Stack=true`. |
| **Client on another machine** | `127.0.0.1` means *that machine itself*, not the server | Use the server's LAN IP (e.g. `192.168.x.x`) and allow port 5050 in the firewall. |
| **Firewall / antivirus** | Blocks connections from other devices | Allow Java or port 5050 through the firewall. |
| **WSL2 / Docker** | `localhost` inside the container or VM is not your host | For Docker use `-p 5050:5050` and make sure the server isn't bound to `127.0.0.1` only. |
| **Idle connection** | `readLine()` can block forever | Set a timeout with `socket.setSoTimeout(30000);` and catch `SocketTimeoutException`. |

---

## 🛠️ Troubleshooting

| Problem | Fix |
| :-- | :-- |
| `Connection refused` | Start the **server first**, then the client. |
| `Address already in use` | Another program is using port 5050. Close it or change the port in both files. |
| `Could not find or load main class` | Run `java` commands from the `Projects/` folder, not from inside `ClientServer/`. |
| Nothing happens after typing | Make sure you pressed **Enter** (messages are sent line by line). |

---

## 🔮 Future Improvements

- [ ] **Multi-client support**: handle each client in its own thread (`ExecutorService`)
- [ ] **Real two-way chat**: separate threads for sending and receiving, so either side can talk anytime
- [ ] **Usernames and broadcast**: show who said what to all connected clients
- [ ] **Configurable host and port** via command-line arguments

---

## 📤 Push to GitHub

```bash
git add .
git commit -m "Add README for TCP Client-Server project"
git push
```

---

## 📄 License

Made for learning. Free to use and modify.