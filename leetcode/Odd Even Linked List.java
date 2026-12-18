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
    public ListNode oddEvenList(ListNode head) {
        
        ListNode odddummy = new ListNode(0);
        ListNode evendummy = new ListNode(0);

        ListNode odd = odddummy;
        ListNode even = evendummy;

        ListNode curr = head;
        // int len = 0;


        // while(curr!=null){
        //     curr = curr.next;
        //     len++;
        // }

        // curr = head;
        int i = 1;

        // for(int i=1;i<=len;i++)
        while(curr!=null){
            if(i%2 != 0){
                odd.next = curr;
                odd = odd.next;
            }else{
                even.next = curr;
                even = even.next;
            }
            curr = curr.next;
            i++;
        }

        odd.next = evendummy.next;
        even.next = null;

        return odddummy.next;
    }
}
