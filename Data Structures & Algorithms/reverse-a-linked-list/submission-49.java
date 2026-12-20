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
    public ListNode reverseList(ListNode head) {
        ListNode prev; 
        ListNode curr; 
        ListNode next; 

        curr = head; 
        prev = null; 


        //      0,1,2,3
        //            p
        //              c
        //              n
    
        while( curr != null ) {
            prev = curr; 
            curr.next = prev; //i'm thinking that the pointer logic is causing the infinite loop
            curr = prev.next; 
            next = curr.next; 
        }
        return prev; 
    }
}
