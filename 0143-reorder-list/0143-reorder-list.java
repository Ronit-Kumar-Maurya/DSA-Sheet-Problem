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
    public ListNode middleOfList(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public ListNode reverseOfList(ListNode head){
        ListNode front = head;
        ListNode prev = null;
        while(front!=null){
            ListNode next = front.next;
            front.next= prev;
            prev=front;
            front=next;
        }
        return prev;
    }
    public void reorderList(ListNode head) {
        if(head == null || head.next == null) return;
        ListNode head1 = middleOfList(head);
        ListNode head2 = reverseOfList(head1);     
        ListNode front1 = head;
        ListNode front2 = head2;
        while(front2.next!=null){
            ListNode next1 = front1.next;
            ListNode next2 = front2.next;
            front1.next = front2;
            front2.next = next1;

            front1 = next1;
            front2 = next2;
        }  
    }
}