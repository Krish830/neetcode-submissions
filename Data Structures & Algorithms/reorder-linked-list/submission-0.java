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
        if(head==null || head.next==null || head.next.next == null)
        { 
            return;
        }
        ListNode slow= head;
        ListNode fast= head; 
        while(fast!=null && fast.next!=null)
         { 
            slow=slow.next; 
            fast=fast.next.next;
         }
         ListNode mid= slow.next;  // finding the mid of the list
         slow.next= null; // detaching the node, and created a second list
         ListNode prev= null; 
         ListNode curr= mid;
         while(curr!=null){ 

            ListNode sec= curr.next;
            curr.next= prev;
            prev= curr; 
            curr= sec;
         } // reverse the second list
         ListNode t1=head;
         ListNode t2= prev;
         while(t2!=null) {  // till the second list is empty
            ListNode m1=t1.next; 
            ListNode m2=t2.next;
            t1.next=t2;
            t2.next=m1; 
            t1=m1;
            t2=m2;


         }
         


        
    }
}
