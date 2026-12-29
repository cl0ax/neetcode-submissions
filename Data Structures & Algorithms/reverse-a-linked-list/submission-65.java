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
        //i remmember when it comes to reversing a single linked list. it's save, flip, move, move
        ListNode prev;
        ListNode curr; 
        ListNode next; 


        prev = null;
        
        curr = head; 

        //  head = [0,1,2,3]
        //        p
        //          c
        //            n
        while( curr != null ) {
            next = curr.next; // ensures next stays ahead of curr
            curr.next = prev; // flipping logic
            prev = curr; 
            curr = next; 
            
        }


        return prev; 
    }
}
