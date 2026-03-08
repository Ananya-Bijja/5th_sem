// Variable Hoisting
//var let const
//Scenario-1
//console.log(name) //Reference Error

//Scenario-2
//console.log(name) //undefined
//var name = "KMIT"

//
//var name
//console.log(name) //undefined
// name = "KMIT"

//Scenario-3
// console.log(name) //undefined
// var name = "KMIT"
// console.log(name) //KMIT

//var name
//console.log(name) //undefined
// name = "KMIT"
//console.log(name) //KMIT

//Scenario-4

// print()
// console.log(name) //Reference error
// function print(){
//     var name = "KMIT"
// }

//Scenario-5

//print()
//console.log(name) //Reference error
// function print(){
//     console.log(name) //undefined
//     var name = "KMIT"
// }


// function print(){
//     var name
//     console.log(name)
//     name = "KMIT"
// }

//Scenario-6

//console.log(name) //Reference error
// function print(){
//     console.log(name)
//     var name = "KMIT"
// }
// print()

//Scenario:7
// printHello()

// function printHello(){
//     console.log("Hello")
// }

//Scenario:8 //ReferenceError: printHi is not defined
// printHi()

// function printHello(){
//     console.log("Hello")

//     function printHi(){
//         console.log("Hi")
//     }
// }

//Scenario:9 
// printHello()

// function printHello(){
//     printHi()
//     console.log("Hello")

//     function printHi(){
//         console.log("Hi")
//     }
// }

//Scenario:10
//let gets hoisted, but without a default intitialization
// console.log(name) 
// let name = "KMIT"

// let name
// console.log(name) 
// name = "KMIT"

//Temporary Dead Zone(TDZ)
//Scenario:11

//let name //hoisted
//name is in TDZ
//name is in TDZ
//name is in TDZ
//name is in TDZ
//console.log(name) //name is in TDZ
//let name = "KMIT"//name = "KMIT"
//name is alive
//console.log(name) //KMIT

//const
//const gets hoisted, but without a default intitialization
//const variables are not modifiable

//Scenario-11:
//console.log(name) //Reference error
//const name = "KMIT"

//Scenario-12:
//console.log(name) //Reference error
//const name = "KMIT"
//console.log(name)
//name = "NGIT" //TypeError: Assignment to constant variable.

//var let const wrt loops
// for(var i=0; i < 2; i++){
//     console.log(i)
// }
// console.log(i)

//internal
// var i

// for(i=0; i < 2; i++){
//     console.log(i)
// }

// for(let i=0; i < 2; i++){
//     console.log(i)
// }
// console.log(i)

for(const i=0; i < 2; i++){
    console.log(i)
}
//console.log(i)

//const a