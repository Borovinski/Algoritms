package task_16;

public class Solution {

    public static void main(String[] args) {
        System.out.println(isPalindromeWithoutSymbol("abca"));     // true
        System.out.println(isPalindromeWithoutSymbol("racecar")); // true
        System.out.println(isPalindromeWithoutSymbol("abc"));     // false
    }

    public static boolean isPalindromeWithoutSymbol(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                String deleteStrLeft = deleteSymbol(s, i);
                String deleteStrRight = deleteSymbol(s, s.length() - 1 - i);
                return isPalindrome(deleteStrLeft) || isPalindrome(deleteStrRight);
            }
        }
        return true;
    }

    public static String deleteSymbol(String str, int index) {
        char[] result = new char[str.length() - 1];
        int j = 0;
        for (int i = 0; i < str.length(); i++) {
            if (i != index) {
                result[j] = str.charAt(i);
                j++;
            }
        }
        return new String(result);
    }

    public static boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("\\s+", "");
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}