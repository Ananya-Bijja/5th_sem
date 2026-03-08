let re1 = /abc/; // literal
let re2 = new RegExp("abc"); // constructor

/*
console.log(/abc/.test("abcde")); // true
console.log(/abc/.test("abxde")); // false

console.log(/\d\d/.test("hi12")); //true

console.log(/^Hi/.test("there Hi"));

console.log(/\d{3}/.test("hi45")); //false
*/
console.log("abc123".match(/\d+/));

