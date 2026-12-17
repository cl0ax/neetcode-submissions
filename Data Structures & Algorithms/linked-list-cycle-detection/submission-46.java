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
        // head = [1,2].   index = 1
        //         s
        //           f
        //


        ListNode f; 
        ListNode s; 

        s = head; 
        f = head; 

        //handling edge case 
        if( head.getLength() <= 0 || s.getLength() <= 2 ){
            return false; 
        }

        while( f != null ) {
            if( s == f ) {
                return true; 
            }
            
            s = s.next; 
            f = f.next.next; 
        }
        return false; 
    }
}
