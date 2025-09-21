package task_14;

public class Solution {

    public static void main(String[] args) {
        String s = "aba ada adpda";
        System.out.println(longestPalindrome(s));

    }

    public static String longestPalindrome(String s) {

        if (s.isBlank()) return "Строка пустая!";

        String[] words = s.toLowerCase().split(" ");
        int maxCount = 0, index = 0;

        //Проверяю каждое слово в строке
        for (int i = 0; i < words.length; i++) {
            int count = 0;
            if (isPalindrome(words[i])) {
                char[] charsStr = strToChar(words[i]); // уже буквы в слове
                for (int j = 0; j < charsStr.length; j++) { //каждое слово в строке на буквы
                    count++;
                }

                if (count > maxCount) {
                    maxCount = count;
                    index = i;
                }
            }
        }

        return words[index];
    }

    //Проверяет одну строку на полиндром
    public static boolean isPalindrome(String s) {
        String[] words = s.toLowerCase().split(" ");
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words[i].length() / 2; j++) {
                if (words[i].charAt(j) != words[i].charAt(words[i].length() - 1 - j)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static char[] strToChar(String str) {
        return str.toCharArray();
    }
}


