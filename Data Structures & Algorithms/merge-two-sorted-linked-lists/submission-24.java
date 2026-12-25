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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode res = new ListNode(0);
        ListNode curr;
        ListNode prev;
        ListNode next; 
        
        curr = res; 


        //      list1 = [1,2,4], list2 = [1,3,5] h = [0,1,2,4]
        //               c                               
        //                                            

        //
        while( list1 != null && list2 != null ) {
            if( list1.val < list2.val ) {
                curr = list1.next;  
                res = list1.val;
            }
            else{
                h.val = list2.val; 
                t = list2.next; 
            }

            h = h.next; 
        }

        return res.next; 
    }
}