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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {     
        ListNode curr1 = l1;
        ListNode curr2 = l2;

        ListNode prev1 = reverse(curr1);
        ListNode prev2 = reverse(curr2);

        ListNode fin = new ListNode(0);
        ListNode tail = fin;
        
        int carry = 0;

        while(prev1 != null || prev2!=null || carry!=0){

            int sum = carry;
            if(prev1!=null){
                sum+=prev1.val;
                prev1 = prev1.next;
            }

            if(prev2!=null){
                sum+=prev2.val;
                prev2 = prev2.next;
            }

            carry = sum/10;
            tail.next = new ListNode(sum%10);
            tail = tail.next;
            
        }

        return reverse(fin.next);

    }

    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
}
