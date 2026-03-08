
const readline=require('readline')
var RL=readline.createInterface(process.stdin,process.stdout);
RL.question("enter: ",(name)=>{
    let x =name;
    let y="";
    for(let i=0;i<x.length;i++){
        let c=x.charAt(i);
        if(c>='a' && c<='z'){
            y=y+c.toUpperCase();
        }
        else if(c>='A' && c<='Z'){
            y=y+c.toLowerCase();
        }
        
    }
    console.log(`output is ${y}`)
})