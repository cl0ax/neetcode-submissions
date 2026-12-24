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
        //  [1,2,4] [1,3,5]
        //  [1,1,2,3,4,5]


        //i'm thinking in having a pointer/node to keep track on each list

        ListNode h1; //head 1
        ListNode h2; //head 2
        ListNode res = new ListNode(); 


        h1 = list1; 
        h2 = list2; 

        //  [1,2,4] [1,3,5]
        //   1
        // `         2

        //  res = []

        while( h1 != null && h2 != null ) { 
            // i'm thinking the the loop cond. will be while we don't reach the end of both lists. 
            // even if one does end. it continues until the other is done as well

            if( h1.val < h2.val ) {
                res.next = h1.val; 
                h1 = h1.next; 

            }
            else{
                res.next = h2.val; 
                h2 = h2.next; 
            }

            
            

        }


        return res; 
    }
}