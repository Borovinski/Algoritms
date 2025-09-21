package task_13;

import java.util.Arrays;

public class Solution {

    public static void main(String[] args) {
        int[] nums_1 = new int[]{1, 2};
        int[] nums_2 = new int[]{3, 4};
        System.out.println(median(nums_1, nums_2));

    }

    public static double median(int[] nums_1, int[] nums_2) {
        int[] mergedArray = new int[nums_1.length + nums_2.length];
        int i = 0, j = 0, k = 0;
        while (i < nums_1.length && j < nums_2.length) {
            if (nums_1[i] <= nums_2[j]) {
                mergedArray[k++] = nums_1[i++];
            } else {
                mergedArray[k++] = nums_2[j++];
            }
        }

        while (i < nums_1.length) {
            mergedArray[k++] = nums_1[i++];
        }
        while (j < nums_2.length) {
            mergedArray[k++] = nums_2[j++];
        }
        System.out.println(Arrays.toString(mergedArray));
        if (mergedArray.length % 2 == 0) {
            return (double) (mergedArray[mergedArray.length / 2] + mergedArray[mergedArray.length / 2 - 1]) / 2;
        } else {
            return mergedArray[mergedArray.length / 2];
        }
    }
}
