/**
 * Examples of JavaScript destructuring
 */

// Array destructuring
const arr = [1, 2, 3, 4];
const [first, second, ...rest] = arr;
console.log(first);   // 1
console.log(second);  // 2
console.log(rest);    // [3, 4]

// Object destructuring
const student = { name: "Alice", age: 21, course: "WT" };
const { name, age } = student;
console.log(name); // Alice
console.log(age);  // 21

// Nested destructuring
const data = {
    info: {
        id: 101,
        details: {
            grade: "A",
            passed: true
        }
    }
};
const { info: { details: { grade, passed } } } = data;
console.log(grade);  // A
console.log(passed); // true

// Function parameter destructuring
function printStudent({ name, age }) {
    console.log(`${name} is ${age} years old.`);
}
printStudent(student); // Alice is 21 years old.

// Default values in destructuring
const [x = 10, y = 20] = [5];
console.log(x); // 5
console.log(y); // 20