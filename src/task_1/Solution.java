package task_1;

public class Solution {

    public double maxAverageRatio(int[][] classes, int extraStudents) {

        while (extraStudents > 0) {

            double maxDelta = -1;
            int maxIndex = 0;

            for (int i = 0; i < classes.length; i++) {

                double passed = classes[i][0];
                double total = classes[i][1];
                double delta = (passed + 1.0) / (total + 1.0) - passed / total;

                if (delta > maxDelta) {
                    maxDelta = delta;
                    maxIndex = i;
                }
            }

            classes[maxIndex][0] += 1;
            classes[maxIndex][1] += 1;
            extraStudents--;

        }

        double sum = 0;
        for (int i = 0; i < classes.length; i++) {
            sum += (double) classes[i][0] / classes[i][1];
        }
        return sum / classes.length;
    }

    public static void main(String[] args) {
        int[][] classes = new int[][]{{1, 2}, {3, 5}, {2, 2}};
        Solution solution = new Solution();

        System.out.println(solution.maxAverageRatio(classes, 2));
    }
}
