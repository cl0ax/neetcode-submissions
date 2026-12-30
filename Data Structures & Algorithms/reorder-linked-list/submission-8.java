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
        ListNode curr = head; 
        ListNode prev = null;

        ArrayList<Integer> res = new ArrayList<>();
        //logic to get the size of a ListNode/Single-LinkedList
        int n = 0; 
        ListNode p = head; 
        while( p != null ) {
            n++; 
            p = p.next; 
        }
        System.out.print(n);

        //   head = [2,4,6,8]
        //          p
        //           c
        //             n




        return head; 
    }
}
