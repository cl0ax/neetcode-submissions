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
    public void reorderList(ListNode head) {
        ListNode prev;
        ListNode curr;
        ListNode next; 

        prev = null;
        curr = head; 
        int n = head.size(); 

        while( curr != null ) {
            next = curr.next; // points to location of next node

            curr.next = prev; //reversing the location of the node

            prev = curr; 
        }

yk what ima call it here. my brain is too fried. 
    }
}
