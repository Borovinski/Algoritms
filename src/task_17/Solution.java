package task_17;

import java.util.Arrays;

public class Solution {

    public static void main(String[] args) {
        convert("abcde", 3);
        System.out.println();
        convert("PAYPALISHIRING", 3);
    }

    public static String convert(String s, int numRows) {
        if (numRows <= 1) {
            System.out.println(s);
            return s;
        }

        int len = s.length();
        int numCols = len;
        char[][] chars = new char[numRows][numCols];

        for (char[] row : chars) {
            Arrays.fill(row, ' ');
        }

        int row = 0, col = 0;
        boolean goingDown = true;

        for (int k = 0; k < len; k++) {
            chars[row][col] = s.charAt(k);

            if (goingDown) {
                if (row == numRows - 1) {
                    goingDown = false;
                    row--;
                    col++;
                } else {
                    row++;
                }
            } else {
                if (row == 0) {
                    goingDown = true;
                    row++;
                } else {
                    row--;
                    col++;
                }
            }
        }

        printMatrix(chars);

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                if (chars[i][j] != ' ') {
                    result.append(chars[i][j]);
                }
            }
        }

       return result.toString();
    }

    private static void printMatrix(char[][] matrix) {
        for (char[] row : matrix) {
            for (char c : row) {
                System.out.print((c == ' ') ? ". " : c + " ");
            }
            System.out.println();
        }
    }
}