function count(arr){
    let res = [0,0];
    for (const num of arr){
        if(num % 2 == 0){
            res[0] = res[0] + 1;
        } else {
            res[1] = res[1] + 1;
        }
    }
    return res
}

console.log(count([1,3,5]))