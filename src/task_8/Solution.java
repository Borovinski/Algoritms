package task_8;

import java.util.LinkedList;

public class Solution {

    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        l1.add(1);
        l1.add(2);
        LinkedList<Integer> l2 = new LinkedList<>();
        l2.add(3);
        l2.add(8);
        System.out.println(addTwoNumbers(l1, l2));

    }

    public static LinkedList<Integer> addTwoNumbers(LinkedList<Integer> l1, LinkedList<Integer> l2) {
        return reverse(sum(reverse(l1), reverse(l2)));
    }

    public static LinkedList<Integer> reverse(LinkedList<Integer> list) {
        int left = 0;
        int right = list.size() - 1;
        for (int i = 0; i < list.size(); i++) {
            if (left < right) {
                swap(list, left, right);
                left++;
                right--;
            }
        }
        return list;
    }

    public static void swap(LinkedList<Integer> list, int i, int j) {
        if (i < 0 || j < 0 || i >= list.size() || j >= list.size()) {
            throw new IndexOutOfBoundsException("Неверные индексы");
        }
        if (i == j) return;
        Integer temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    public static LinkedList<Integer> sum(LinkedList<Integer> l1, LinkedList<Integer> l2) {
        LinkedList<Integer> result = new LinkedList<>();
        int i = l1.size() - 1;
        int j = l2.size() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {

            int x = (i >= 0) ? l1.get(i) : 0;
            int y = (j >= 0) ? l2.get(j) : 0;

            int sum = x + y + carry;
            result.addFirst(sum % 10);
            carry = sum / 10;

            i--;
            j--;
        }
        return result;
    }
}
