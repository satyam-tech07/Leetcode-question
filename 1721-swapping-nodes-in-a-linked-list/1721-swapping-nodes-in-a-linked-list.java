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
    public ListNode swapNodes(ListNode head, int k) {
        //my approsch
        int count=0;
        ListNode temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
      ListNode  tempp=head;
        for(int i=1;i<k;i++){
            tempp=tempp.next;

        }
        int val1=tempp.val;
        ListNode x=head;
        for(int j=1;j<count-k+1;j++){
            x=x.next;
        }
        int val2=x.val;
        tempp.val=val2;
        x.val=val1;
        return head;
    }
}