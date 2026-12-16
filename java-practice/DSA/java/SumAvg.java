public class SumAvg {
    public static long sum(int[] nums){
        long sum = 0;
        for (int num : nums){
            sum = sum + num;
        }
        return sum;
    }
    public static double average(int[] nums){
        if (nums.length == 0){
            throw new IllegalArgumentException("cannot divide by zero");
        }
        return (double) sum(nums) / nums.length;        
    }


    public static void main(String[] args){
        System.out.println(sum(new int[]{1, 2, 3, 4}) + " " + average(new int[]{1, 2, 3, 4}));
        System.out.println(sum(new int[]{5}) + " " + average(new int[]{5}));
        System.out.println(sum(new int[]{-3, 3}) + " " + average(new int[]{-3, 3}));
        System.out.println(sum(new int[]{2_000_000_000, 2_000_000_000}) + " "
                + average(new int[]{2_000_000_000, 2_000_000_000}));
        System.out.println(sum(new int[]{}));
        try {
            average(new int[]{});
        } catch (IllegalArgumentException e) {
            System.out.println("Blocked: " + e.getMessage());
        }
    }

}