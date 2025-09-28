package array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class TwoSum {

    public static void twoSum(int[] nums, int target) {
        List<List<Integer>> pairs = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            int compliment = target - nums[i];
            if(set.contains(compliment)) {
                List<Integer> pair = new ArrayList<>();
                pair.add(compliment);
                pair.add(nums[i]);
                pairs.add(pair);
            }
            set.add(nums[i]);
        }
        for(List<Integer> pair : pairs) {
            System.out.println(pair);
        }
    }
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 13;
        twoSum(nums, target);
    }
}
