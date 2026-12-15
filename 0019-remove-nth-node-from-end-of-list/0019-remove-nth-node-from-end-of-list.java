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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // if(head == null) return head;
        // int len = 0;
        // ListNode temp = head;
        // while(temp != null)
        // {
        //     len++;
        //     temp = temp.next;
        // }
        // if(len == n) return head.next;
        // int k = len - n;
        // temp = head;
        // while(temp != null)
        // {
        //     k--;
        //     if(k == 0)
        //     {
        //         ListNode nextNode = temp.next;
        //         temp.next = nextNode.next;
        //         nextNode.next = null;
        //     }
        //     temp = temp.next;
        // }
        // return head;
        if(head == null) return head;
        ListNode slow = head;
        ListNode fast = head;
        for(int i = 0;i<n;i++)
        {
            fast = fast.next;
        }     
        if(fast == null) return head.next;
        while(fast.next != null)
        {
            fast = fast.next;
            slow = slow.next;
        }   
        // ListNode deleteNode = slow.next;
        slow.next = slow.next.next;
        // deleteNode.next = null;
        return head;
    }
}
