public class SumTimer{
    public static long sum(long n){
        return n * (n + 1) / 2;
    }

    public static void main(String[] args){
        long result = sum(100000);
        System.out.println(result);
    }
}