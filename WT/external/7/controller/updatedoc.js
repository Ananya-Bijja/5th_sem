const Student = require('../model/student.js');

module.exports = async (req, res) => {
    try {
        let updateObj = {};

        if (req.body.name) updateObj.name = req.body.name;
        if (req.body.id) updateObj.id = req.body.id;
        if (req.body.course) updateObj.course = req.body.course;
        if (req.body.branch) updateObj.branch = req.body.branch;

        await Student.updateOne({ name: req.body.cname }, { $set: updateObj });

        res.render('update', { status: "Student Details Updated Successfully" });
    } catch (error) {
        console.log(error);
        res.render('update', { status: "Cannot Update Student Details. Try Again." });
    }
};
