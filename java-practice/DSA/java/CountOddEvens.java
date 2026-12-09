import java.util.Arrays;

public class CountOddEvens{
    public static void main(String[] args){
        System.out.println(Arrays.toString(check(new int[]{1,2,4})));
    }

    public static int[] check(int[] arr){
        int[] res = new int[2];
        for (int num : arr){
                if(num % 2 == 0){
                res[0] = res[0] + 1;
            } else {
                res[1] = res[1] + 1;
            }
        }
        return res;
    }
}