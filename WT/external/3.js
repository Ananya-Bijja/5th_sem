// server.js

const http = require('http');

// Read port from command line argument
// Example: node server.js 4000
const port = process.argv[2];

// If no port is given, show error and exit
if (!port) {
    console.log("Please provide a port number.\nExample: node server.js 3000");
    process.exit(1);
}

// Create a server
const server = http.createServer((req, res) => {
    res.writeHead(200, { "Content-Type": "text/plain" });
    res.end(`Node server running on port ${port}`);
});

// Start the server
server.listen(port, () => {
    console.log(`Server started at http://localhost:${port}`);
});
