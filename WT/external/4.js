const fs=require('fs')
try{
    let data=fs.readFileSync('my-ile.txt','utf-8')
console.log(data);
}
catch(e){
    console.error(e.stack);
}