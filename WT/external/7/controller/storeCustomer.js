const Student = require('../model/student.js');

module.exports = async (req, res) => {
    try {
        await Student.create(req.body);
        res.render('register', { status: "Student Details Inserted Successfully" });
    } catch (error) {
        console.log(error);
        res.render('register', { status: "Can Not Insert Student Details. Please Try Again" });
    }
};
