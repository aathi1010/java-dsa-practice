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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);

        dummy.next = head;

        ListNode grpprev = dummy;

        while(true){

            ListNode kth = grpprev;

            int n = 0;

            while(kth != null && n<k){
                kth = kth.next;
                n++;
            }

            if(kth == null){
                break;
            }

            ListNode groupnext = kth.next;
            ListNode groupstart = grpprev.next;

            ListNode prev = groupnext;
            ListNode curr = groupstart;

            while(curr != groupnext){
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            grpprev.next = kth;
            grpprev = groupstart;
        }

        return dummy.next;    

    }
}
