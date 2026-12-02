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
    public ListNode insertionSortList(ListNode head) {
        ListNode d = new ListNode(0);
        ListNode temp = head;
        while(temp != null){
            ListNode prev = d;
            ListNode nextn = temp.next;
            while(prev.next != null && prev.next.val < temp.val) prev = prev.next;

            temp.next = prev.next;
            prev.next = temp;

            temp = nextn;
        }
        return d.next;
    }
}
