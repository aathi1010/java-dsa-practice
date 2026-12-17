/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int len1 = 0;
        int len2 = 0;

        ListNode cu1 = headA;
        ListNode cu2 = headB;

        ListNode curr1 = headA;
        ListNode curr2 = headB;

        while(cu1 != null){
            len1++;
            cu1 = cu1.next;
        }
        while(cu2 != null){
            len2++;
            cu2 = cu2.next;
        }

        int jump = 0;
        if(len1>len2){
            jump = len1-len2;
        }else{
            jump = len2-len1;
        }

        while(jump>0){
            jump--;
            if(len1>len2){
                curr1 = curr1.next;
            }else{
                curr2 = curr2.next;
            }
        }

        while(curr1 != null && curr2 != null){
            if(curr1 == curr2) return curr1;
            curr1 = curr1.next;
            curr2 = curr2.next;
        }
        return null;
    }
}
