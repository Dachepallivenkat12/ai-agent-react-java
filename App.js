import React, { useState } from "react";

function App() {
  const [input, setInput] = useState("");
  const [messages, setMessages] = useState([]);

  const sendMessage = async () => {
    if (!input) return;

    const res = await fetch("http://localhost:8082/api/ask", {
      method: "POST",
      headers: {
        "Content-Type": "text/plain"
      },
      body: input
    });

    const data = await res.text();

    setMessages([
      ...messages,
      { type: "user", text: input },
      { type: "bot", text: data }
    ]);

    setInput("");
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>AI Agent Assistant</h2>

      <div style={{ minHeight: 300, border: "1px solid gray", padding: 10 }}>
        {messages.map((msg, i) => (
          <div key={i}>
            <b>{msg.type === "user" ? "You" : "Agent"}:</b> {msg.text}
          </div>
        ))}
      </div>

      <br />

      <input
        value={input}
        onChange={(e) => setInput(e.target.value)}
        style={{ width: "70%" }}
      />

      <button onClick={sendMessage}>Send</button>
    </div>
  );
}

export default App;