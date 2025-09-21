package task_27;

//Берём первую букву первой строки, проверяем, совпадает ли она у всех строк.
//Если совпадает → идём к следующей букве.
//Если не совпадает или строка закончилась → останавливаемся.
public class Solution {
    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flow", "flower"}));
    }

    public static String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strs[0].length(); i++) { //берем первый элемент строки
            char ch = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (ch != strs[j].charAt(i) || j >= strs[i].length()) {
                    return sb.toString();
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}
