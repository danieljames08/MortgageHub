import java.util.Arrays;
public class MinMax{
    public static int[] minMax(int[] arr){
        if (arr.length == 0){
            // throw new IllegalArgumentException("Not valid");
        }
        int min = arr[0];
        int max = arr[0];
        for (int i=1 ; i<arr.length; i++){
            if (arr[i] < min){
                min = arr[i];
            }
            if (arr[i] > max){
                max = arr[i];
            }
        }
        return new int[]{min, max};
    }

    public static void main(String[] args){
        try{
            int[] result = minMax(new int[]{});
            System.out.println(Arrays.toString(result));
        } catch (Exception e){
            System.out.println("Blocked: " + e.getMessage());
        }
        
    }
}