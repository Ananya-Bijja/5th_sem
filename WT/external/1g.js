var myArray = [3, 0, 2, 5, -1, 4, 1 ];
function quickSort(myArray){
    if(myArray.length<=1) return myArray;
    let left=[]
    let right=[]
    let newarray=[]
    let pivot=myArray.pop();
    let length=myArray.length;
    for(let i=0;i<length;i++){
        if(myArray[i]>=pivot){
            right.push(myArray[i]);
        }
        else{
            left.push(myArray[i]);
        }
    }
    return newarray.concat(quickSort(left),pivot,quickSort(right));
}
console.log(quickSort(myArray))