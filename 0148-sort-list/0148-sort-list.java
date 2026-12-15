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
    public static ListNode findMiddle(ListNode head)
    {
        
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static ListNode merge2LL(ListNode head1,ListNode head2)
    {
        
        ListNode dNode=new ListNode(-1);
        ListNode temp=dNode;
        ListNode t1=head1;
        ListNode t2=head2;
        while(t1!=null && t2!=null)
        {
            if(t1.val<t2.val)
            {
                temp.next=t1;
                temp=t1;
                t1=t1.next;
            }
            else
            {
                temp.next=t2;
                temp=t2;
                t2=t2.next;
            }
        }
        if(t1!=null) temp.next=t1;
        else temp.next=t2;
        return dNode.next;
        
    }

    public ListNode sortList(ListNode head) {
        if(head==null||head.next==null) return head;
        ListNode middle=findMiddle(head);
        ListNode leftHead=head;
        ListNode rightHead=middle.next;
        middle.next=null;
        leftHead=sortList(leftHead);
        rightHead=sortList(rightHead);
        return merge2LL(leftHead,rightHead);
    }
}