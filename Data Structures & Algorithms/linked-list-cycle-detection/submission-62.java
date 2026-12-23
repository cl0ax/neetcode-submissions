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
        

        //from what I remember. this involves a fast and slow pointer

        ListNode f;
        ListNode s; 

        f = head.next.next;
        s = head.next; 



        while( f != null && f.next != null ) { //i rememered the additional guard
            if( f == s ) {
                return true; //if true, it means there is a cycle
            }



            s = slow.next.next; 
            f = fast.next.next;
        }
        
        
        
        return fast ; 
    }
}
