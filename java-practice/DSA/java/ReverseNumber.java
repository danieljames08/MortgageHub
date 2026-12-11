public class ReverseNumber{
    public static long reverse(long n){
        long rev = 0;
        while(n != 0){
            long digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        return rev;
    }

    public static void main(String[] args){
        long result = reverse(1_534_236_469);
        System.out.println(result);
    }
}