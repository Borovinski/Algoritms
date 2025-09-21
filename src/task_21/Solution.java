package task_21;

public class Solution {
    public static void main(String[] args) {
        System.out.println(myAtoi("-12"));
    }

    public static int myAtoi(String s) {
        if (s == null || s.length() == 0) return 0;
        s = s.trim();                                   //убирает вначале и в конце
        char[] chars = s.toCharArray();
        char[] charsResult = new char[chars.length];
        int j = 0;
        if (chars[0] == '+' || chars[0] == '-') {
            charsResult[j++] = chars[0];

            for (int i = 1; i < chars.length; i++) {
                if (chars[i] >= '0' && chars[i] <= '9') {
                    charsResult[j++] = chars[i];
                } else {
                    break;
                }
            }
        } else {
            for (int i = 0; i < chars.length; i++) {
                if (chars[i] >= '0' && chars[i] <= '9') {
                    charsResult[j++] = chars[i];
                } else {
                    break;
                }
            }
        }

        String result = new String(charsResult, 0, j);
        if (result.isEmpty() || result.equals("+") || result.equals("-")) {
            return 0;
        }
        return Integer.parseInt(result);
    }
}
