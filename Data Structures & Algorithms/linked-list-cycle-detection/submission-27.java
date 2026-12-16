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

class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fast; 
        ListNode slow; 
        ListNode curr; 

        slow = head; 
        slow = slow.next; 
        fast = head;
        fast = fast.next.next;
        curr = head; 

        while(fast != null) {
            if( slow == fast ) {
                return true; 
            }
            else if( fast == null ) {
                return false; 
            }

            slow = slow.next; 
            fast = fast.next; 
        }

        return false; 
    }
}
