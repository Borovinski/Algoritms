package task_32;

public class Solution {

    public static class ListNode {
        int val;
        ListNode next;

        public ListNode() {
        }

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            ListNode curr = this;
            while (curr != null) {
                sb.append(curr.val);
                if (curr.next != null) sb.append(" -> ");
                curr = curr.next;
            }
            return sb.toString();
        }

        public static void main(String[] args) {
            ListNode element_1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
            System.out.println(element_1);
            removeNthFromEnd(element_1, 2);
            System.out.println(element_1);

        }

        public static ListNode removeNthFromEnd(ListNode head, int n) {
            if (head == null) return null;
            ListNode curr = head;
            ListNode dummy = new ListNode(0, head); //Фиктивный узел перед головой (1 - ым элементом)
            //Считаем длину односвязного списка
            int lenList = 0;
            while (curr != null) {
                curr = curr.next;
                lenList++;
            }
            int positionDelete = lenList - n;
            curr = dummy;
            for (int i = 0; i < positionDelete; i++) {
                curr = curr.next;
            }
            curr.next = curr.next.next;
            return dummy.next;
        }
    }
}
