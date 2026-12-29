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
        ListNode curr; 
        ListNode res = new ListNode(0);
        // res = [0,]
        //  list1 = [1,2,4], list2 = [1,3,5]

        curr = res; 

        while( list1 != null && list2 != null ) {
            //merging logic 
            if( list1.val < list2.val ) {
                curr.next = list1; //merging list1 val into res
                list1 = list1.next; //incremented since val merged into res
            }
            else{// same here but for list2
                curr.next = list2;
                list2 = list2.next; 
            }
            curr = curr.next; //ensures we move places before merging a new val 
        }

        if( list1 != null ) {
            curr.next = list1; 
        }
        else{
            curr.next = list2; 
        }


        return res.next; //forgot leftovers
    }
}