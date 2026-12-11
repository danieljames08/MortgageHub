public class Prime{
    public static boolean prime(int n){
        if (n == 0 || n == 1){
            return false;
        }
        for (int i = 2; i * i <= n; i++){
            if (n % i == 0){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args){
        int n = 1229;
        boolean result = prime(n);
        if (result == true){
            System.out.println(n + " is not a prime number");
        } else {
            System.out.println(n + " is a prime number");
        }
    }
}