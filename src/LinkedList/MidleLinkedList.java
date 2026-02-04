package LinkedList;

public class MidleLinkedList {

    /**
     * Definition for singly-linked list.
     * public class ListNode {
     *     int val;
     *     ListNode next;
     *     ListNode() {}
     *     ListNode(int val) { this.val = val; }
     *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     * }
     */

    public ListNode middleNodeFastSlow(ListNode head) {
        if(head==null || head.next == null) return head;
        ListNode slow=head,fast=head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public ListNode middleNode(ListNode head) {

        ListNode current = head;

        if (current == null) return current;

        int counter = 0;

        while(current != null) {
            current = current.next;
            counter++;
        }

        ListNode current2 = head;

        int middle = counter / 2;

        while(middle > 0 && current2 != null) {
            current2 = current2.next;
            middle--;
        }

        return current2;
    }
}
