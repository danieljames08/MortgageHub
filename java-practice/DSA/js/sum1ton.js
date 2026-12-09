function sum(n){
    if (n == 0){
        return n
    } else {
        return n + sum(n-1)
    }
}
console.log(sum(100000))

