const http=require('http');
const fs=require('fs');

const htmldata=fs.readFileSync('./node/index.html','utf8')
const server=http.createServer((req,res)=>{
    //res.end(htmldata);
    //console.log("A request has received");
    //routes

    const path=req.url;
    
    if(path=='/' || path=='/home')
        res.end(htmldata);
    else if(path=='/about')
        res.end("abouttttttt");
    else if(path=='/contact')
        res.end("contacttttt");
    else{
        res.end("404");
    }
})
server.listen(3000,'127.0.0.1',()=>{
    console.log("Server started");
})