const WebSocket=require("ws");
const wss=new WebSocket.Server({port:4002});

wss.on("connection",function(ws){
    ws.on("message",function(msg){
        wss.clients.forEach(function(client){
            client.send(msg);
        })
    })
})