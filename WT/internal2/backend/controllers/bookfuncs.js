const Book=require('../models/books');

exports.getAllBooks=async(req,res)=>{
    try {
        const books=await Book.find();
        res.json({success:true,data:books});
    } catch (error) {
        res.status(500).json({success:false,message:error.message});
    }
}

exports.getBookById=async(req,res)=>{
    try {
        const book=await Book.findById(req.params.id);
        if(!book) return res.status(404).json({success:false,message:"not found"});
        res.json({success:true,data:book});
    } catch (error) {
        res.status(500).json({success:false,message:error.message});
    }
    
}

exports.addNewBook=async(req,res)=>{
    try {
        const {title,author,year,price} = req.body;
        const image=req.file?req.file.filename:"";
        const newbook= new Book({title,author,year,price,image});
        await newbook.save();
        res.status(201).json({success:true,message:"book created",data:newbook});
    } catch (error) {
        res.status(500).json({success:false,message:error.message});
    }
}

exports.deleteBook=async(req,res)=>{
    try {
        const book=await Book.findByIdAndDelete(req.params.id);
        if(!book) return res.status(404).send("not found");
        res.json({success:true,message:"deleted"});
    } catch (error) {
        res.status(500).json({success:false,message:error.message});
    }
}

exports.updateBook=async(req,res)=>{
    try {
        const {title,author,year,price} = req.body;
        
        const updateData={title,author,year,price};
        if (req.file) {
      updateData.image = req.file.filename; // FIXED
    }
        const up=await Book.findByIdAndUpdate(req.params.id,updateData,{new:true});
        if(!up) return res.status(404).send("not found");
        res.json({success:true,message:"updated",data:up});
       
    } catch (error) {
        res.status(500).json({success:false,message:error.message});
    }
}