const WebSocket = require("ws");

const ws = new WebSocket("ws://localhost:4000");

ws.on("open", () => {
  console.log("Connected to server");
  ws.send("Hello from Node.js client!");
  ws.send("How are you?");
});

ws.on("message", (msg) => {
  console.log("From server:", msg.toString());
});

ws.on("close", () => {
  console.log(" Disconnected from server");
});
