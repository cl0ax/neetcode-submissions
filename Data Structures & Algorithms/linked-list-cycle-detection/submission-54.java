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
    public boolean hasCycle(ListNode head) {
        // head = [1,2].   index = 1
        //         s
        //           f
        //


        ListNode f; 
        ListNode s; 

        s = head; 
        f = head; 
        //int length = s.getLength();

        // //handling edge case 
        // if( length <= 0 ){
        //     return false; 
        // }
        // else if( length <= 2 ){
        //     s = s.next; 
        //     f = f.next.next; 

        //     if( f == s ) {
        //         return true; 
        //     }
        // }



        while( f != null && f.next != null ) {
            s = s.next; 
            f = f.next.next;
            if( s == f ) {
                return true; 
            }
             
        }
        return false; 
    }
}

//This is where I left off before the timer ran out like a minute early. I'm just gonna go ahead and look at the past solution and see what I got what I was able to recall correctly 
