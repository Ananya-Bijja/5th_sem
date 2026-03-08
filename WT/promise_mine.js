const { resolve } = require("path");

let is_shop_open=true;
//babystep 1
let order=(time,work)=>{
    return new Promise((resolve,reject)=>{
        if (is_shop_open) {
            setTimeout(()=>{
                work();
                resolve();

            },time);
        } else {
            reject();
        }
    })
}

//babystep 2
// our promise has 2 parts:
//resolved[ice cream delivered]
//rejected [customer didnt get ice cream]
