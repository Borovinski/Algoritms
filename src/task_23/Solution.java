package task_23;

import java.util.Arrays;

public class Solution {

    public static void main(String[] args) {
        System.out.println(isMatch("aa", "a"));     // false
        System.out.println(isMatch("aa", "a*"));    // true
        System.out.println(isMatch("ab", ".*"));    // true
        System.out.println(isMatch("aab", "c*a*b"));// true
        System.out.println(isMatch("mississippi", "mis*is*p*.")); // false
    }

    public static boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();

        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true; // пустая строка совпадает с пустым шаблоном

        // обработка случая типа a*, a*b*, ...
        for (int j = 2; j <= m; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 2];
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                char sc = s.charAt(i - 1);
                char pc = p.charAt(j - 1);

                if (pc == sc || pc == '.') {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (pc == '*') {
                    // 0 повторений предыдущего символа
                    dp[i][j] = dp[i][j - 2];
                    // 1+ повторений предыдущего символа
                    char prev = p.charAt(j - 2);
                    if (prev == '.' || prev == sc) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                }
            }
        }

        return dp[n][m];
    }


    //функция которая переводит звездочку в предыдщий символ
    public static char[] convert(String str) {
        char[] chars = str.toCharArray();
        for (int i = 1; i < chars.length; i++) {
            if (chars[i] == '*') {
                chars[i] = chars[i - 1];
            }
        }
        return chars;
    }
}





