import java.util.HashMap;
import java.util.Map;

public class Ports {
    public static void main(String[] args){
        System.out.println("sum of evens?" + " " + sumEvens(new int[]{1,2,3,4}));
        System.out.println("word count?" + " " + wordCount("the cat the dog"));
        System.out.println("is palindrome?" + " " + isPalindrome("A man, a plan, a canal: Panama"));
    }

    private static boolean isPalindrome(String s){
        String res = s.toLowerCase().replaceAll("[^a-z0-9]","");
        return new StringBuilder(res).reverse().toString().equals(res);
    }

    private static int sumEvens(int[] nums){
        int sum = 0;
        for(int num = 0; num < nums.length; num++){
            if (nums[num] % 2 == 0){
                sum = sum + nums[num];
            }
        }
        return sum;
    }

    private static Map<String,Integer> wordCount(String word){
        Map<String,Integer> m = new HashMap<>();
        String[] wor = word.toLowerCase().split("\\s+");
        for (String w : wor){
            m.put(w, m.getOrDefault(w,0) + 1);
        }
        return m;
    }
}