package task_1.optimaze;
import java.util.PriorityQueue;

public class Solution {
    public double maxAverageRatio(int[][] classes, int extraStudents) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            double deltaA = gain(a[0], a[1]);
            double deltaB = gain(b[0], b[1]);
            return Double.compare(deltaB, deltaA);
        });

        for (int[] cls : classes) {
            pq.offer(cls);
        }

        while (extraStudents-- > 0) {
            int[] best = pq.poll();
            best[0]++;
            best[1]++;
            pq.offer(best);
        }

        double sum = 0;
        for (int[] cls : pq) {
            sum += (double) cls[0] / cls[1];
        }

        return sum / classes.length;
    }

    private double gain(int passed, int total) {
        return (double) (passed + 1) / (total + 1) - (double) passed / total;
    }

    public static void main(String[] args) {
        int[][] classes = new int[][]{{2, 4}, {3, 9}, {4, 5}, {2, 10}};
        Solution solution = new Solution();
        System.out.println(solution.maxAverageRatio(classes, 4));
    }
}
