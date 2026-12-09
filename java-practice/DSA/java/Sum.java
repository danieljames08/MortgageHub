public class Sum{
    public static void main(String[] args){
        try {
            System.out.println(sum(100000));
        } catch (StackOverflowError e) {
            System.out.println("Stack overflow occurred: " + e);
        }
    }
    private static long sum(long n){
        if (n == 0){
            return n;
        } else {
            return n + sum(n-1);
        }
    }
}