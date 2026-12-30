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



        fast = head; 
        slow = head; 

        while( curr != null && curr.next != null ) {
            //putting a  guard for the pointer as well
            fast = fast.next.next; //ahead of one, tail basically 
            slow = slow.next; // our head


            if( slow == fast ){
                return true; 
            }
        }
        return false; 
    }
}
