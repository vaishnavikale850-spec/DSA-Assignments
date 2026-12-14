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
    public ListNode modifiedList(int[] nums, ListNode head) {
        if(head == null){
            return head;
        }
        Set<Integer> hs = new HashSet<>();
        for(int i = 0; i<nums.length; i++){
            hs.add(nums[i]);
        }
        ListNode temp = head;
        ListNode dNode = new ListNode(-1);
        ListNode mover = dNode;
        while(temp != null){
           if(!hs.contains(temp.val)){
                ListNode newNode = new ListNode(temp.val);
                mover.next = newNode;
                mover = newNode;
            }
            temp = temp.next;
        }
        return dNode.next;
    }
}