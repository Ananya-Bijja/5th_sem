//functions
//1. regular function
//Scenario-1
// hello()
// function hello(){
//     console.log("Javascript")
// }
// Scenario-2
// hello("KMIT")
// function hello(name){
//     console.log(`Javascript ${name}`)
// }

//2. arrow functions
// Scenario-1
// hello = () =>{
//     console.log("Hello")
// }
// hello()
// Scenario-2 //not allowed 
// hello()
// hello = () =>{
//     console.log("Hello")
// }

// Scenario-3

// let hello = () => console.log("Hello")

// hello()

// Scenario-4

// var hello = (a) => console.log(`Hello ${a}`)

// hello("KMIT")

//difference between regular function and arrow functions
//regular functions gets hoisted but arrow functions not hoisted
//No argument binding in arrow functions
//this behaviour
//arrow functions cannot be the constructors
//ARROW FUNCTIONS CANNOT BE DECLARED


// Scenario-5
//No argument binding in arrow functions
// function regular(){
//     console.log("regular ", arguments)
// }
// regular(1, 10, true, "hello")
//arguments is object

// const arrow = () => 
//     console.log("arrow ", arguments)

// const arrow = (...args) => 
//     console.log("arrow ", args)

// arrow(1, 10, true, "hello")

// Scenario-6:
//this behaviour (lexical vs dynamic)
//normal functions automatically create a this variable which references the object that calls the function
// const obj = {
// 	name: "hari",
// 	age: 200,
// 	print: function() {
// 		console.log(this)
// 	}
// }

// obj.print()
// {name: 'hari', age: 200, print: ƒ}

// Scenario-7
// const obj2 = {
// 	name: "hari",
// 	age: 200,
// 	print: function() {
// 		function print2() {
// 			console.log(this)
// 		}
// 		print2()
// 	}
// }

// obj2.print()
//Window object would be return

// Scenario-8

// const obj = {
// 	name: "hari",
// 	age: 200,
// 	print: () => {
// 		console.log(this)
// 	}
// }

// obj.print()


//arrow functions do not create their own this binding, so accessing this in such functions would reference the inherited this from the parent scope

// Scenario-9
// const obj2 = {
// 	name: "hari",
// 	age: 200,
// 	print: function() {
// 		print2 = () =>{
// 			console.log(this)
// 		}
// 		print2()
// 	}
// }

// obj2.print()
// {name: "hari", age: 200, print:f}

// Scenario-10
// class Animal{
// 	constructor(name, noOfLegs){
// 		this.name = name
// 		this.noOfLegs = noOfLegs
// 	}
	
// 	sayName(){
// 		console.log(`My name is ${this.name}`)
// 	}
// }
// const Dog = new Animal("Bingo", 4)
// const Bird = new Animal("Steer", 2)
// Dog.sayName();
// Bird.sayName();

// Scenario-11
// class Animal{
// 	constructor = (name, noOfLegs) =>{
// 		this.name = name
// 		this.noOfLegs = noOfLegs
// 	}
	
// 	sayName(){
// 		console.log(`My name is ${this.name}`)
// 	}
// }
// const Dog = new Animal("Bingo",4)
// const Bird = new Animal("Steer", 2)
// Dog.sayName();
// Bird.sayName();

//Uncaught SuntaxError: Classes may not have a filed name 'constuctor'

//Scenario-12
//ARROW FUNCTIONS CANNOT BE DECLARED
// when we dont'have name after function, its function expression
// that means using the function keyword without a name creates a function expression

// const printHello2 = function(){
// 	console.log('hello2')
// }
// printHello2()

// Scenario-13:
// Arrow functions are function expressions which you need to assign to a variable if you want to use the function

// const printHello3 = () => {
// 	console.log('hello3')
// }
// printHello3()

//3. Callback Functions
//A callback is a function that you pass into 
// another function so it can be called at the
//  appropriate time.

//Scenario-14
// function greet(name, cbFn) {
//   console.log("Hello " + cbFn(name));
// }

// function toUpper(str) {
//   return str.toUpperCase();
// }

// greet("Bilahari", toUpper); // Hello BILAHARI

//Scenario-15
//Anonymous Callback 
// const nums = [1, 2, 3];
// nums.forEach(function(n, i) {
//   console.log(`Index ${i}: ${n}`);
// });

//Scenario-16
//Arrow Callback
// const doubled = nums.map(n => n * 2);
// console.log(doubled);


//Built-in array methods are higher-order functions that use callbacks.

//Scenario-17
// Async Callback (Timer)
// console.log("Start");
// setTimeout(() => console.log("Runs later"), 2000);
// console.log("End");

//Task
// Write a repeat(n, fn) function 
// that calls fn(i) n times.

// 1. Define your repeat utility
// function repeat(n, fn) {
//   for (let i = 0; i < n; i++) {
//     fn(i);
//   }
// }
// // 2. Define your callback separately
// function sayHello(i) {
//   console.log("Hello #" + i);
// }
// // 3. Pass it to repeat
// repeat(3, sayHello);

// ==============
// function repeat(n, fn) {
//   for (let i = 0; i < n; i++) {
//     fn(i);
//   }
// }

// repeat(3, function(i) {
//   console.log("Hello #" + i);
// });



//========================
// function repeat(n, fn) {
//   for (let i = 0; i < n; i++) {
//     fn(i);
//   }
// }
// repeat(3, i => console.log("Hello #" + i));

//Scenario-18:
// function doSomething(fn) {
//   fn();
// }
// doSomething(() => console.log("Hello")); // from your example

// function add(a, b) { return a + b; }
// function divide(a, b) { return a / b; }
// function calculate(x, y, operationFn) {
//   return operationFn(x, y);
// }
// console.log(calculate(2, 2, add));    // 4
// console.log(calculate(2, 2, divide)); // 1


//4. Higher-Order Functions (HOFs)
//A Higher-Order Function is any function 
// that takes one or more functions as arguments 
// or returns a function.

//All callbacks are involved in HOF usage, but HOF is the host function.

// Built in HOF
// forEach(fn)
// map(fn)
// filter(fn)
// reduce(fn, init)
// some(fn)	
// every(fn)

//Task: Transform Student Scores 
// const students = [
//   { name: "Ava", score: 78 },
//   { name: "Ben", score: 92 },
//   { name: "Cara", score: 65 }
// ];

// // Map -> grade label
// const withGrade = students.map(s => ({
//   ...s,
//   grade: s.score >= 90 ? "A" : s.score >= 75 ? "B" : "C"
// }));

// // Filter -> passing
// const passing = withGrade.filter(s => s.score >= 70);

// // Reduce -> average
// const avg = students.reduce((sum, s) => sum + s.score, 0) / students.length;

// console.log(withGrade);
// console.log(passing);
// console.log(avg.toFixed(2));

//5. Currying
// Converting a function that takes multiple 
// arguments into a sequence of functions 
// that each take one argument (or fewer) and 
// return another function until all args are 
// supplied.
// Reuse with fixed parameters (configure once, use many times)

// Build specialized functions from generic ones
//Scenario-19:
// Curried add
// const add = a => b => a + b;
// console.log(add(2)(3)); // 5

//Scenario-20:
// Manual Currying Example (Tax Calculator Scenario)

//Base function:
// function calcPrice(base, taxRate, discount) {
//   return (base + base * taxRate) - discount;
// }

//Curried:
// const calcPriceC = taxRate => discount => base =>
//   (base + base * taxRate) - discount;

// const gst18 = calcPriceC(0.18);     // lock tax
// const gst18Less50 = gst18(50);      // lock discount
// console.log(gst18Less50(1000));     // compute when base known

// console.log(calcPriceC(0.18)(50)(1000))

//6. IIFE
// An Immediately Invoked Function Expression (IIFE) is a function that you define and call in one go. It’s wrapped in parentheses to turn the function declaration into an expression, then followed by () to invoke it immediately.
//Scenario-21
// Basic Anonymous IIFE
// (function() {
//   console.log("Hello from IIFE!");
// })();

//Scenario-22
// Named IIFE
// (function initApp() {
//   console.log("App initialized");
// })();

// intiApp() //Not valid call

//Scenario-23
//IIFE with Parameters
// (function(userName) {
//   console.log(`Welcome, ${userName}!`);
// })("Bilahari");

//Scenario-24
//Arrow‑Function IIFE
(() => {
  console.log("Arrow IIFE says hi!");
})();


//  JavaScript Assignment: Movie Library Manager
//  Problem Statement:
// You are building a mini JavaScript application to manage a library of movies. Each movie has:
// A title
// A release year
// A genre
// A rating (out of 10)
// Your goal is to:
// Allow adding movies
// Search movies by genre or year
// Compute the average rating
// Display all movies using an IIFE
//  Tasks:
//  Task 1: Variable Declarations
// Use const to define an empty array called movieLibrary.
// Use let and const appropriately inside functions when declaring local variables.

//  Task 2: Add Movie Function
// Create a function expression called addMovie that takes movie details (title, year, genre, rating) and adds an object to movieLibrary.

// // Example:
// addMovie("Inception", 2010, "Sci-Fi", 8.8);
// Task 3: Search Functions
// Write a regular function called searchByGenre(genre) that returns all movies of that genre.
// Write an arrow function called searchByYear that takes a year and returns movies from that year.

//  Task 4: Compute Average Rating
// Create a regular function called getAverageRating() that calculates and returns the average rating of all movies.

//  Task 5: Display All Movies
// Use an IIFE (Immediately Invoked Function Expression) to log all movies in the library on load.













//Mini Functional App Demo
// Goal: Filter movies above a rating, map titles, count results — uses callbacks, built-in HOFs, arrow functions, and partial application.
// const movies = [
//   { title: "Inception", rating: 8.8, genre: "Sci-Fi" },
//   { title: "Matrix", rating: 8.7, genre: "Sci-Fi" },
//   { title: "Golmaal", rating: 6.5, genre: "Comedy" }
// ];

// // HOF factory returns a predicate
// const minRating = min => movie => movie.rating >= min;

// const goodMovies = movies.filter(minRating(8));
// const titles = goodMovies.map(m => m.title);
// console.log(titles); // ["Inception", "Matrix"]








