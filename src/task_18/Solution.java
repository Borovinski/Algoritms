package task_18;

public class Solution {

    public static void main(String[] args) {
        System.out.println(convert("helloworld", 4));
    }

    public static String convert(String s, int numCols) {
        int n = s.length();
        int numRows = (n + numCols - 1) / numCols;

        char[][] matrix = new char[numRows][numCols];
        int k = 0;

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                if (k < n) {
                    matrix[i][j] = s.charAt(k++);
                } else {
                    matrix[i][j] = ' ';
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < numCols; j++) {
            for (int i = 0; i < numRows; i++) {
                if (matrix[i][j] != ' ') {
                    sb.append(matrix[i][j]);
                }
            }
        }

        return sb.toString();
    }
}
