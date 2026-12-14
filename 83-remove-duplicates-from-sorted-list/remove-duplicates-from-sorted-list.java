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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode temp = head;
        ListNode front = head.next;
        while(front != null){
            if(temp.val == front.val){
                temp.next = front.next;
                front = temp.next;
            }else{
                temp = front;
                front = front.next;
            }
        }
        return head;
        
    }
}