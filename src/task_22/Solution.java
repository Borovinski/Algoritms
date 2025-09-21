package task_22;

import java.util.Arrays;

public class Solution {

    public static void main(String[] args) {
        System.out.println(isPalindrome(122321));
    }

    public static boolean isPalindrome(int x) {
        if (x < 0)
            return false;
        int originalX = x;
        int countArr = 0;
        while (x > 0) {
            x = x / 10;
            countArr++;
        }
        int[] arr = new int[countArr];
        for (int i = 0; i < countArr; i++) {
            arr[i] = originalX % 10;
            originalX /= 10;
        }

        boolean isPalindrome = true;
        for (int i = 0; i < countArr / 2; i++) {
            if (arr[i] != arr[countArr - 1 - i]) {
                isPalindrome = false;
            }
        }
        return isPalindrome;
    }
}
