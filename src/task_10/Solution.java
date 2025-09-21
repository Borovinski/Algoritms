package task_10;

public class Solution {

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 1, 2, 3, 2};
        System.out.println(sumElements(arr,2));
    }

    public static int sumElements(int[] arr, int k) {

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int maxSum = sum;

        for (int right = k; right < arr.length; right++) {
            sum += arr[right];
            sum -= arr[right - k];
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}
