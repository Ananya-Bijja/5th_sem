const mongoose=require('mongoose');

const books=new mongoose.Schema({
    title:{
        type: String,
        required: [true,"book required"],
        maxLength: 100,
        trim:true
    },
    author:{
        type:String,
        required:[true,"no author"],
        trim:true
    },
    year:{
        type:Number,
        required:[true,"year"],
        min:[1000,"min 1000"],
        max:[new Date().getFullYear(),"cant be in future"]
    }
    ,
    price:{
        type:Number,
        required:true
    },
    image:{
        type:String,
        default:"default.jpg"

    },
    createdAt:{
        type:Date,
        default:Date.now
    }
})

module.exports=mongoose.model("BOOK",books);