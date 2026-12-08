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
        Stack st = new Stack();
        ListNode temp = head;
        while(temp != null){
            st.push(temp.val);
            temp = temp.next;
        } 
        temp = head;
        while(temp != null){
            if((int)st.peek() == temp.val){
                st.pop();
                temp = temp.next;
            }else{
                return false;
            }
        }  
        return true;
    }
}