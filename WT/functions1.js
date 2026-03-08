/*greet(); 
 let greet = ()=>{
    console.log("Hello, World!"); 
}


// Output: Hello, World! 
function multiplyAll(...numbers) { 
return numbers.reduce((product, n) => product * n, 1); 
} 
console.log(multiplyAll(2,2, 3, 4)); // Output: 24 


function minMaxAvg(arr) { 
const min = Math.min(...arr); 
const max = Math.max(...arr); 
const avg = arr.reduce((a, b) => a + b) / arr.length; 
return [ min, max, avg]; 
} 
const result = minMaxAvg([1, 2, 3, 4]); 
console.log(result[0])
// result: { min: 1, max: 4, avg: 2.5 } 

/*
const getUser = (x,y) => x*y; 
let res=getUser(5,4)
console.log(res)

*/
function Timer() { 
this.seconds = 0; 
setInterval(() => { 
this.seconds++; 
console.log(this.seconds); 
}, 1000); 
} 
Timer(); // Works as expected with arrow function

/*

function runOperation(a, b, op) { 
return op(a, b); 
} 
console.log(runOperation(2, 3, (x, y) => x + y)); // Output: 5 */