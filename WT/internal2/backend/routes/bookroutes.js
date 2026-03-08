const path=require('path');
const multer=require('multer');
const express=require('express');

const router=express.Router();
const {getAllBooks,getBookById,addNewBook,deleteBook,updateBook}=require('../controllers/bookfuncs');

const storage=multer.diskStorage({
    destination: function(req,file,cb){
        cb(null,path.join(__dirname,"../uploads"));
    },
    filename: function(req,file,cb){
        cb(null,Date.now()+path.extname(file.originalname));
    }
})

const upload=(multer({storage:storage}));

router.get('/get',getAllBooks);
router.get('/get/:id',getBookById);
router.post('/add',upload.single('image'),addNewBook);
router.put('/update/:id',upload.single('image'),updateBook);
router.delete('/delete/:id',deleteBook);

module.exports=router;