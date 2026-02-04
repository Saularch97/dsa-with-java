package LinkedList;

public class HasCycle {
    public boolean hasCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            // needs to be here since they start at the same point, could cause false
            if(slow == fast) {
                return true;
            }
        }

        return false;
    }
}
