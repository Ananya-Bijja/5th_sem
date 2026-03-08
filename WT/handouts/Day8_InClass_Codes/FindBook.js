/* FindBook
You are given a collection of books objects in a library.
Request the user's library ID 
and assist them in determining whether the book is available at the library.

Input Format:
-------------
Line 1: A number, represents libraryId

Output Format:
--------------
Line 2: A string, please refer sample output

Sample Input 1:
---------------
5

Sample Output 1:
----------------
Book with libraryId 5 : 'The Old Man and the Sea' by 'Ernest Hemingway' is available.


Sample Input 2:
---------------
10

Sample Output 2:
----------------
Sorry! Book with libraryId 10 is not available.

*/
let library = [
    {
        title: 'The Great Gatsby',
        author: 'Francis Scott Fitzgerald',
        libraryId: 1
    },
    {
        title: 'The Catcher in the Rye',
        author: 'J. D. Salinger',
        libraryId: 2
    },
    {
        title: 'The Grapes of Wrath',
        author: 'John Steinbeck, Robert DeMott',
        libraryId: 3
    },
    {
        title: 'The Catcher in the Rye',
        author: 'The Road Ahead',
        libraryId: 4
    },
    {
        title: 'The Old Man and the Sea',
        author: 'Ernest Hemingway',
        libraryId: 5
    },
    {
        title: 'Of Mice and Men',
        author: 'John Steinbeck',
        libraryId: 6
    },
    {
        title: 'A Song of Ice and Fire',
        author: 'R. R. Martin',
        libraryId: 7
    }
];
let readline=require('readline').createInterface({input:process.stdin,output:process.stdout});
let libraryId;
readline.question('',function(line){
        libraryId=parseInt(line);
        solution(libraryId);
        readline.close();
    });
 
function solution(libraryId){
    //Write your logic here
    flag = false;
    for (let i = 0; i < library.length; i++) 
       {
        let book = `'${library[i].title}'  by '${library[i].author}'`;
        if (library[i].libraryId===libraryId) {
            console.log(`Book with libraryId ${libraryId} : ${book} is available.`)
          flag = true;
        } 
       }
       
     if(!flag)
        console.log(`Sorry! Book with libraryId ${libraryId} is not available.`)
        
}

/*
Test Cases:
case = 1
input =1
output =Book with libraryId 1 : 'The Great Gatsby'  by 'Francis Scott Fitzgerald' is available.
case = 2
input =2
output =Book with libraryId 2 : 'The Catcher in the Rye'  by 'J. D. Salinger' is available.
case = 3
input =3
output =Book with libraryId 3 : 'The Grapes of Wrath'  by 'John Steinbeck, Robert DeMott' is available.
case = 4
input =4
output =Book with libraryId 4 : 'The Catcher in the Rye'  by 'The Road Ahead' is available.
case = 5
input =5
output =Book with libraryId 5 : 'The Old Man and the Sea' by 'Ernest Hemingway' is available.
case = 6
input =6
output =Book with libraryId 6 : 'Of Mice and Men'  by 'John Steinbeck' is available.
case = 7
input =7
output =Book with libraryId 7 : 'A Song of Ice and Fire'  by 'R. R. Martin' is available.
case = 8
input =10
output =Sorry! Book with libraryId 10 is not available.
*/
