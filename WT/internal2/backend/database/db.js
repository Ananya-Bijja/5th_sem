const mongoose=require('mongoose');

connectToDB=async()=>{
    try{
        await mongoose.connect('mongodb://127.0.0.1:27017/BookStore31');
        console.log("connected");

    }
    catch(e){
        console.error(e);
        process.exit(1);
    }
};

module.exports=connectToDB;