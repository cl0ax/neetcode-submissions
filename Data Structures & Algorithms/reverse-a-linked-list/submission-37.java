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
        next = head; 
        prev = null; 


        while( curr != null ) {

            prev = curr; //saving curr location before it moves

            curr = curr.next; //movement logic +1 
            next = curr.next; //movement logic to stay ahead of curr

            //we need the reverse logic

            next.next = curr; //should point next's next location to curr. this would reverse it no?

            curr.next = prev; //same thing here ^

            prev.next = null; 


        }
        return curr; 
    }
}
