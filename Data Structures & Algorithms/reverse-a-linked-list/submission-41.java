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
        LinkedNode prev;        
        LinkedNode curr;
        LinkedNode next; 

        curr = head; 
        prev = null; 

        //  0,1,2,3
        //    p
        //  <-  c
        //    <-  n
        while( curr != null ) {
            //SAVE IT BEFORE MOVING curr
            prev = curr; //saves curr's state before moving
            //movement logic
            curr = curr.next; // curr moves +1 
            next = curr.next; // ensures next is always in front of curr

             


            // logic for reversing 

            //would next go first? 
            next.next = curr;

            curr.next = prev; 
 
        }
        return prev; 
    }
}