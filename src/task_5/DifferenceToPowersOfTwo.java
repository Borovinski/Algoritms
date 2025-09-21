package task_5;

public class DifferenceToPowersOfTwo {
    public int makeTheIntegerZero(int num1, int num2) {
        for (int k = 1; k < 60; k++) {
            long x = num1 - (long) k * num2;
            if (x < 0) continue;
            if (x < k) continue;
            if (Long.bitCount(x) <= k && k <= x) {
                return k;
            }
        }
        return -1;
    }

}
