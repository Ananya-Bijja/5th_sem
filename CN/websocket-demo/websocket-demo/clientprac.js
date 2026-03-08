const WebSocket=require("ws");
const ws=new WebSocket("ws://localhost:4002");

ws.on("open",()=>{
    console.log("estab;ished");
    ws.send("hello");
    ws.send("hi");
})

ws.on("message",(msg)=>console.log(msg.toString()))
ws.on("close",()=>console.log(close))