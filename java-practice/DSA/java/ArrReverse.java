import java.util.Arrays;
public class ArrReverse {
    public static void reverse(int[] nums){
        if (nums.length != 0){
            int left = 0;
            int right = nums.length - 1;
            while (right > left){
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;

                left++;
                right--;
            }
        }
    }

    public static void main(String[] args){
        int[] arr = new int[]{};
        reverse(arr);
        System.out.println("reversed: " + Arrays.toString(arr));
    }
}