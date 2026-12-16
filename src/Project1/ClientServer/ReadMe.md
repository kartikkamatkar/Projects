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