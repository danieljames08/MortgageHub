import java.math.BigInteger;

public class Factorial{
    public static void main(String[] args){
        System.out.println(factorial(-1));
    }

    public static BigInteger factorial(int n){
        if (n < 0){
            throw new IllegalArgumentException("Value is not valid");
        }
        BigInteger fact = BigInteger.ONE;
        for (int i = 1; i<=n; i++){
            fact = fact.multiply(BigInteger.valueOf(i));
        }
        return fact;

    }
}