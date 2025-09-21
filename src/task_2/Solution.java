package task_2;

public class Solution {

    public static int numberOfPairs(int[][] points) {

        int count = 0;

        for (int i = 0; i < points.length; i++) {
            int ax = points[i][0];
            int ay = points[i][1];

            for (int j = 0; j < points.length; j++) {
                if (i == j) {

                    continue;
                }
                int bx = points[j][0];
                int by = points[j][1];
                if (ax <= bx && ay >= by) {
                    boolean empty = true;
                    for (int k = 0; k < points.length; k++) {
                        if (k == i || k == j) {
                            continue;
                        }
                        int cx = points[k][0];
                        int cy = points[k][1];
                        int left = Math.min(ax, bx);
                        int right = Math.max(ax, bx);
                        int top = Math.max(ay, by);
                        int bottom = Math.min(ay, by);
                        if (cx >= left && cx <= right && cy >= bottom && cy <= top) {
                            empty = false;
                            break;
                        }
                    }
                    if (empty) {
//                        System.out.println("Пара подходит: A=(" + ax + "," + ay + ") B=(" + bx + "," + by + ")");
                        count++;
                    }
                }
            }

        }
        return count;
    }

    public static void main(String[] args) {
        int[][] arr = new int[][]{{3, 1}, {1, 3}, {1, 1}};
        int[][] arr_1 = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        System.out.println(numberOfPairs(arr_1));
        System.out.println(numberOfPairs(arr));
    }
}
