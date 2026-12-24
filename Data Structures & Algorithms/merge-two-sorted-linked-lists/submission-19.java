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
        

        ListNode h1; //head 1
        ListNode h2; //head 2
        ListNode res = new ListNode();
        ListNode curr = res;  


        h1 = list1; 
        h2 = list2; 

        //  [1,2,4] [1,3,5]
        //         1
        // `               2

        //  res = [0,1,1,2,3,4,5]
        //                     c
        //           s = [1,1,2,3,4,5]
        // return res.next (for now let's say it's "s")

        while( h1 != null && h2 != null ) { 
            // i'm thinking the the loop cond. will be while we don't reach the end of both lists. 
            // even if one does end. it continues until the other is done as well

            if( h1.val < h2.val ) {
                curr.next = h1; 
                h1 = h1.next; 

            }
            else{
                curr.next = h2; 
                h2 = h2.next; 
            }
            curr = curr.next; 
        }

        if( h1 != null ) {
            curr.next = h1; 
        }
        else{
            curr.next = h2; 
        }

        return res.next; 
    }
}