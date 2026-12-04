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
    public ListNode swapPairs(ListNode head) {
        if( head==null || head.next==null) return head;
        ListNode prev= null;
        ListNode temp = head;
        ListNode ans =head!=null? temp.next: head;
        while(temp!=null && temp.next!=null){
             ListNode next= null;
          
               next = temp.next;
               temp.next= temp.next.next;
               next.next=temp;
                if( prev!=null){
                    prev.next =next;
                    prev=temp;
                }
               else  prev = temp;
                temp = temp.next;
                System.out.println(temp);
           
        }
        return ans;
    }
}