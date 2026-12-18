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
    public ListNode partition(ListNode head, int x) {
        
        ListNode lowdummy = new ListNode(0);
        ListNode highdummy = new ListNode(0);

        ListNode small = lowdummy;
        ListNode large = highdummy;

        ListNode curr = head;

        while(curr != null){
            if(curr.val < x){
                small.next = curr;
                small = small.next;
            }else{
                large.next = curr;
                large = large.next;
            }
            curr = curr.next;
        }

        small.next = highdummy.next;
        large.next = null;

        return lowdummy.next;
    }
}
