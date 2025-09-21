package task_7.optimaze;

public class Solution {

    public static int[] twoSum(int[] nums, int target) {
        int sum = 0;
        int index_1 = 0;
        int index_2 = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            sum += nums[i];
            if (sum == target) {
                index_1 = i;
                index_2 = i + 1;
                break;
            }
            sum = nums[i];
        }
        return new int[]{index_1, index_2};
    }
}
