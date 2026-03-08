const express = require("express");
const mongoose = require("mongoose");

const app = express();
app.use(express.urlencoded({ extended: true }));

// MongoDB Connection
mongoose.connect("mongodb://127.0.0.1:27017/studentDB")
  .then(() => console.log("MongoDB Connected"))
  .catch(err => console.log(err));

// Schema + Model
const Student = mongoose.model("Student", new mongoose.Schema({
  roll: Number,
  name: String,
  age: Number,
  department: String,
  year: Number,
  sem: Number
}));

// Home Page
app.get("/", (req, res) => {
  res.send(`
    <h1>Student CRUD Website</h1>
    <a href="/create">Create Student</a><br><br>
    <a href="/read">Read Student</a><br><br>
    <a href="/update">Update Student</a><br><br>
    <a href="/delete">Delete Student</a>
  `);
});

/* ------------ CREATE ------------ */
app.get("/create", (req, res) => {
  res.send(`
    <h2>Create Student</h2>
    <form action="/create" method="POST">
      Roll: <input name="roll" required><br><br>
      Name: <input name="name" required><br><br>
      Age: <input name="age"><br><br>
      Department: <input name="department"><br><br>
      Year: <input name="year"><br><br>
      Sem: <input name="sem"><br><br>
      <button type="submit">Create</button>
    </form><br><a href="/">Back</a>
  `);
});

app.post("/create", async (req, res) => {
  const student = new Student(req.body);
  await student.save();
  res.send("<h2>Student Created Successfully!</h2><a href='/'>Back</a>");
});

/* ------------ READ ------------ */
app.get("/read", (req, res) => {
  res.send(`
    <h2>Read Student</h2>
    <form action="/read" method="POST">
      Roll: <input name="roll" required>
      <button type="submit">Search</button>
    </form><br><a href="/">Back</a>
  `);
});

app.post("/read", async (req, res) => {
  const stu = await Student.findOne({ roll: req.body.roll });
  if (!stu)
    return res.send("<h2>Student Not Found!</h2><a href='/'>Back</a>");

  res.send(`
    <h2>Student Details</h2>
    Roll: ${stu.roll}<br>
    Name: ${stu.name}<br>
    Age: ${stu.age}<br>
    Dept: ${stu.department}<br>
    Year: ${stu.year}<br>
    Sem: ${stu.sem}<br><br>
    <a href="/">Back</a>
  `);
});

/* ------------ UPDATE ------------ */
app.get("/update", (req, res) => {
  res.send(`
    <h2>Update Student</h2>
    <form action="/update" method="POST">
      Roll (to update): <input name="roll" required><br><br>
      New Name: <input name="name"><br><br>
      New Age: <input name="age"><br><br>
      New Department: <input name="department"><br><br>
      New Year: <input name="year"><br><br>
      New Sem: <input name="sem"><br><br>
      <button type="submit">Update</button>
    </form><br><a href="/">Back</a>
  `);
});

app.post("/update", async (req, res) => {
  const updated = await Student.updateOne({ roll: req.body.roll }, { $set: req.body });
  if (updated.matchedCount === 0)
    return res.send("<h2>No student found!</h2><a href='/'>Back</a>");

  res.send("<h2>Student Updated Successfully!</h2><a href='/'>Back</a>");
});

/* ------------ DELETE ------------ */
app.get("/delete", (req, res) => {
  res.send(`
    <h2>Delete Student</h2>
    <form action="/delete" method="POST">
      Roll: <input name="roll" required>
      <button type="submit">Delete</button>
    </form><br><a href="/">Back</a>
  `);
});

app.post("/delete", async (req, res) => {
  const deleted = await Student.deleteOne({ roll: req.body.roll });
  if (deleted.deletedCount === 0)
    return res.send("<h2>Student Not Found!</h2><a href='/'>Back</a>");

  res.send("<h2>Student Deleted Successfully!</h2><a href='/'>Back</a>");
});

/* ------------ START SERVER ------------ */
app.listen(3000, () => console.log("Server running → http://localhost:3000"));