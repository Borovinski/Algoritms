package task_26;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public static void main(String[] args) {
        System.out.println(intToRoman(1240));
        System.out.println(RomainToInt("XV"));
    }

    public static String intToRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] romans = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            if (num >= values[i]) {
                num -= values[i];
                sb.append(romans[i]);
            }
        }
        return sb.toString();
    }

    public static int RomainToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        char[] str = s.toCharArray();
        int res = 0;
        for (int i = 1; i < str.length; i++) {
            int value = map.get(str[i - 1]);
            int valueNext = map.get(str[i]);
            if (value >= valueNext) {
                res += value;
            } else {
                res -= value;
            }
        }
        res += map.get(str[str.length - 1]);
        return res;
    }
}


