package task_12;

public class Solution {

    public static void main(String[] args) {
        int[] arr = new int[]{1, 0, 1, 3};
        System.out.println(minSum(arr, 2));
    }

    // Найти k эл-ов, которые даю минимальную сумму
    public static int minSum(int[] arr, int k) {
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int minSum = sum;

        for (int right = k; right < arr.length; right++) {
            sum += arr[right];
            sum -= arr[right - k];         // однимаем те же k и двигаем окно
            minSum = Math.min(minSum, sum);
        }
        return minSum;
    }
}
