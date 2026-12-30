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
        ListNode res = ListNode(0);
                ListNode curr = res; 

        //logic to get the size of a ListNode/Single-LinkedList
        int n = 0; 
        ListNode p = head; 
        while( p != null ) {
            n++; 
            p = p.next; 
        }


        int idx = 0; 
        while( head != null ) {

            
            curr = head; 
            head = head.next; 



            curr = curr.next; 
            idx++; 
        }

        //   head = [2,4,6,8]
        //          p
        //           c
        //             n




    
    }
}
