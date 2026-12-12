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
        ListNode lesshead=new ListNode(-1);
        ListNode lesstail=lesshead;
        ListNode greaterhead=new ListNode(-1);
        ListNode greatertail=greaterhead;

        ListNode temp=head;
        while(temp!=null){
            if(temp.val<x){
                ListNode nodeinsert=temp;
                temp=temp.next;
                nodeinsert.next=null;
                lesstail.next=nodeinsert;
                lesstail=nodeinsert;


                //  ListNode newnode=new ListNode(temp.val);
                //  lesshead.next=newnode;
                //  lesstail=newnode;

            }else{
                //  ListNode newnode=new ListNode(temp.val);
                //  greaterhead.next=newnode;
                //  greatertail=newnode;
                  ListNode nodeinsert=temp;
                temp=temp.next;
                nodeinsert.next=null;
                greatertail.next=nodeinsert;
                greatertail=nodeinsert;

            }
            // temp=temp.next;
        }

        // greaterhead=greaterhead.next;
        // lesshead= lesshead.next;
        lesstail.next=greaterhead.next;
        //  greaterhead=greaterhead.next;
        lesshead= lesshead.next;
        greatertail.next=null;

        return lesshead;
    }
}