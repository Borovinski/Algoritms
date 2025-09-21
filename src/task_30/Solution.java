package task_30;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {

    public static void main(String[] args) {
        System.out.println(getStrWithDig('2'));
        System.out.println(letterCombinations("2"));
    }

    public static List<String> letterCombinations(String digits) {
        char[] chars = new char[digits.length()];
        List<String> result = new ArrayList<>();
        for (int i = 0; i < digits.length(); i++) {
            chars[i] = digits.charAt(i);
            result.add(getStrWithDig(chars[i]));
        }

        return combinations(result);
    }

    //По числу
    public static String getStrWithDig(char a) {
        Map<Character, String> phoneMap = new HashMap<>();
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");
        StringBuilder sb = new StringBuilder();
        for (char key : phoneMap.keySet()) {
            if (key == a) {
                sb.append(phoneMap.get(key));
            }
        }
        return sb.toString();
    }

    public static Object convert(List<String> input) {
        if (input == null || input.isEmpty()) {
            return new ArrayList<String>();
        }

        if (input.size() == 1) {
            String s = input.get(0);
            List<String> letters = new ArrayList<>();
            for (char c : s.toCharArray()) {
                letters.add(String.valueOf(c));
            }
            return letters;
        } else {
            List<String[]> result = new ArrayList<>();
            for (String s : input) {
                String[] arr = new String[s.length()];
                for (int i = 0; i < s.length(); i++) {
                    arr[i] = String.valueOf(s.charAt(i));
                }
                result.add(arr);
            }
            return result;
        }
    }

    public static List<String> combinations(List<String> input) {
        List<String> result = new ArrayList<>();

        if (input == null || input.isEmpty()) {
            return result;
        }

        if (input.size() < 2) {
            return (List<String>) convert(input);
        }

        result.addAll(List.of(input.get(0).split("")));

        for (int i = 1; i < input.size(); i++) {
            String letters = input.get(i);
            List<String> temp = new ArrayList<>();

            for (String prefix : result) {
                for (char c : letters.toCharArray()) {
                    temp.add(prefix + c);
                }
            }

            result = temp;
        }
        return result;
    }
}
