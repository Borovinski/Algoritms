package task_6;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public static void main(String[] args) {
        int[] arr = new int[]{1, 1, 1, 2};
        System.out.println(countGood(arr, 2));


    }

    public static long countGood(int[] nums, int k) {
        int count = 0;
        for (int start = 0; start < nums.length; start++) {
            Map<Integer, Integer> subMassive = new HashMap<>();
            int pairs = 0;
            for (int end = start; end < nums.length; end++) {
                int newValue = nums[end];
                pairs += subMassive.getOrDefault(newValue, 0);
                subMassive.put(newValue, subMassive.getOrDefault(newValue, 0) + 1);

                if (pairs >= k) {
                    count++;
                }
            }
        }
        return count;
    }
}
