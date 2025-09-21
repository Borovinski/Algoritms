package task_11;

import java.util.Arrays;

public class Solution {

    public static void main(String[] args) {
        int[] arr = new int[]{2, 3, 5, 10, 3};
        System.out.println(Arrays.toString(average(arr, 2)));
    }

    public static double[] average(int[] arr, int k) {

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        double[] result = new double[arr.length - k + 1];
        result[0] = (double) sum / k;

        for (int right = k; right < arr.length; right++) {
            sum += arr[right];
            sum -= arr[right - k];
            result[right - k + 1] = sum / k;
        }
        return result;
    }

}
