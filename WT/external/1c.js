nums=[1, 2, 2, 4, 5, 4, 7, 8, 7, 3, 6];
uniqueElem=[];
nums.forEach(element => {
    if(!uniqueElem.includes(element)){
        uniqueElem.push(element);
    }
});
console.log(uniqueElem)