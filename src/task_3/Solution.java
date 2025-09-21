package task_3;

public class Solution {

    public static int findClosest(int x, int y, int z) {
        if (Math.abs(z - x) > Math.abs(z - y)) {
            return 2;
        } else if (Math.abs(z - x) < Math.abs(z - y)) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println(findClosest(3, -3, 0));
    }
}
