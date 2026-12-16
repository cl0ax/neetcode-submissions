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
        
        fast = head;
        
        curr = head; 

        while(curr != null) {
            curr = curr.next; 
            slow = slow.next; 
            fast = fast.next.next;
            if( slow == fast ) {
                return true; 
            }
            else if( fast == null ) {
                return false; 
            }
             
            
        }

        return false; 
    }
}
