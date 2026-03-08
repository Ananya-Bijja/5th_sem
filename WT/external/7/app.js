var express = require('express');
var app = express();
const path = require('path');
const mongoose = require('mongoose');

// Middleware
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

// EJS setup
app.set('views', path.join(__dirname, 'view'));
app.set('view engine', 'ejs');

// MongoDB connection
mongoose.connect('mongodb://localhost/external')
.then(() => console.log("MongoDB connected successfully"))
.catch(err => console.log(err));

// Controllers
const homeController = require('./controller/index');
const newCustomerController = require('./controller/newCustomer');
const storeCustomerController = require('./controller/storeCustomer');
const searchStudentController = require('./controller/searchStudent');
const searchdbController = require('./controller/searchdb');
const updateCustomerController = require('./controller/updateCustomer');
const updatedocController = require('./controller/updatedoc');

// Routes
app.get('/', homeController);
app.get('/page/register', newCustomerController);
app.post('/customer/register', storeCustomerController);

app.get('/page/search', searchStudentController);
app.post('/student/fetch', searchdbController);

app.get('/page/update', updateCustomerController);
app.post('/customer/update', updatedocController);

// Server start
app.listen(3000, () => console.log("Server running on port 3000"));
