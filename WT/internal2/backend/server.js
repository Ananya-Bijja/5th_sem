const express=require('express');
const path=require('path');
const connectToDB=require('../backend/database/db');
const bookRoutes=require('../backend/routes/bookroutes');
const dotenv=require('dotenv');
const app=express();
const cors = require("cors");
dotenv.config();
app.use(cors({
    origin:["http://127.0.0.1:5500","http://localhost:5500"],
    methods: "GET,POST,PUT,DELETE",
    credentials: true
}))

app.use(express.json())
connectToDB();
app.use(express.static(path.join(__dirname,"../frontend")));
app.use('/uploads',express.static(path.join(__dirname,"uploads")));

app.use('/api/books',bookRoutes);

app.get('/',(req,res)=>{
    res.sendFile(path.join(__dirname,'../frontend','index.html'));
})

const PORT=process.env.PORT||3010;
app.listen(PORT,()=>console.log(`http://localhost:${PORT}`));