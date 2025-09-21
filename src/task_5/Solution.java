package task_5;

public class Solution {

    public static int nearestPowerOfTwo(int n) {
        if (n <= 1) return 1;

        int down = Integer.highestOneBit(n);
        int up = (down == n) ? n : down << 1;

        return (n - down <= up - n) ? down : up;
    }

    public static int makeTheIntegerZero(int num1, int num2) {
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(nearestPowerOfTwo(33));
    }
}

