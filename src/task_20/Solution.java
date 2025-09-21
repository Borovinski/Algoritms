package task_20;

public class Solution {

    public static void main(String[] args) {
        System.out.println(reverseSum(-124));
    }

    public static int reverseSum(int x) {
        int sum = 0;
        boolean negative = x < 0;
        x = Math.abs(x);
        while (x > 0) {
            int digit = x % 10;
            x /= 10;
            sum += digit;
        }
        return negative ? -sum : sum;
    }
}
