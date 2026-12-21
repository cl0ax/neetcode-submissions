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
            //save, flip, move, move
            next = curr.next; //save
            curr.next = prev; //flip 
            prev = curr; //move
            curr = next; //move

        }

        return prev; 
    }
}
