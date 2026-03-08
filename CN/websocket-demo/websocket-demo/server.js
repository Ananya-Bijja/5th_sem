const WebSocket = require('ws');
const wss = new WebSocket.Server({ port: 4000 });

wss.on('connection', function (ws) {
  ws.on('message', function (message) {
    // Broadcast to all clients
    wss.clients.forEach(function (client) {
      if (client.readyState === WebSocket.OPEN) {
        client.send(message);
      }
    });
  });
});

console.log('WebSocket server started on ws://localhost:4000');
