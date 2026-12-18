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
        LinkedHashMap<Integer, Integer> hm = new LinkedHashMap<>();
        ListNode temp = head;
        while(temp!=null){
            hm.put(temp.val, (hm.getOrDefault(temp.val,0) + 1));
            temp = temp.next;
        }
        ListNode result = new ListNode(-1);
        ListNode mover = result;
        for(Integer key : hm.keySet()){
            if(hm.get(key) == 1){
                ListNode newNode = new ListNode(key);
                mover.next = newNode;
                mover = newNode;
            }
        }
        return result.next;
    }
}