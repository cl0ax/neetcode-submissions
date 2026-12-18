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
        //      [0,1,2,3]
        //       p
        //         c
        //           n


        ListNode prev; 
        ListNode curr;
        ListNode next; 

        curr = head; 
        prev = null; 


        while( curr != null ) {
            next = curr.next; //movement logic to stay ahead of curr
            curr.next = prev; //same thing here ^


            prev = curr; //saving curr location before it moves

            curr = next; //movement logic +1 
        }
        return prev; 
    }
}
