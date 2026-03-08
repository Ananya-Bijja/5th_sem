const Student = require('../model/student.js');

module.exports = async (req, res) => {
    try {
        const student = await Student.find({ id: req.body.rollno });

        console.log(student);

        res.render('search', { stuData: student, view: true });
    } catch (error) {
        console.log(error);
        res.render('search', { stuData: [], view: true });
    }
};
