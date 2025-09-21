package task_9;

import java.util.HashSet;

public class Solution {


    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("pwwkew"));
    }

    public static int lengthOfLongestSubstring(String s) {

        if (s == null || s.length() == 0) {
            return 0;
        }

        s.replaceAll("\\s+", "");

        char[] chars = s.toCharArray();

        int left = 0;
        int maxLength = 0;
        HashSet<Character> set = new HashSet<>();

        for (int i = 0; i < chars.length; i++) {
            while (set.contains(chars[i])) {
                set.remove(chars[left]);
                left++;
            }
            set.add(chars[i]);
            maxLength = Math.max(maxLength, i - left + 1);
        }

        return maxLength;
    }
}
