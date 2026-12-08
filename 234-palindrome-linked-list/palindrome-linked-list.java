import java.util.*;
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
    public boolean isPalindrome(ListNode head) {
        ListNode temp = head;
        ListNode fast = head;
        ListNode slow = head;
   
   // FIND MIDDLE ELEMENT

    while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
    }

   // REVERSE ELEMENT FORM MIDDLE 

    ListNode pre = null;
    while(slow != null){
        ListNode next = slow.next;
        slow.next = pre;
        pre = slow;
        slow = next;
    }

    while(pre != null){
        if(temp.val != pre.val){
            return false;
        }
        temp = temp.next;
        pre = pre.next;
    }
   return true;

    }
}