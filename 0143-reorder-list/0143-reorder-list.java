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
       ListNode slow=head;
       ListNode fast=head;
       while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
       }
       ListNode mid=slow;
       ListNode curr=mid.next;
       mid.next=null;
       ListNode prev=null;
       ListNode next;
       while(curr!=null){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;

       }
       ListNode lh=head;
       ListNode rh=prev;
       ListNode nl;
       ListNode nr;
       while(lh!=null && rh!=null){
        nl=lh.next;
        lh.next=rh;
        nr=rh.next;
        rh.next=nl;
        lh=nl;
        rh=nr;
       }
       
    
        
    }
}