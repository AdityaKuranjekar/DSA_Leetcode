/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode temp = head;
        if(temp == null || temp.next == null) return false ;
        temp = temp.next;

        while(temp != null && temp.next != null) {
            if(temp == head) return true;
            temp = temp.next.next;
            head = head.next;
        }

        return false;
    }
}