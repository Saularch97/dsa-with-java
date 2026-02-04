package LinkedList;

public class ReverseLinkedList {
    // iterative
    public ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while(curr!=null){
            ListNode temp = curr.next;   //step1
            curr.next = prev;            //step2 null <- 1 2 -> 3 -> 4 -> 5 -> null
            prev = curr;                 //step3
            curr = temp;                 //step4
        }

        return prev;
    }

    // recursive
    public ListNode reverseList1(ListNode head) {
        if (head == null) return null;

        ListNode newHead = head;

        if(head.next != null) {
            newHead = reverseList1(head.next);
            head.next.next = head;
        }
        // [1, 2]
        // head = 1
        // head.next = 2
        // head.next.next = null
        // head.next.next  = 1
        head.next = null;

        return newHead;
    }
}
