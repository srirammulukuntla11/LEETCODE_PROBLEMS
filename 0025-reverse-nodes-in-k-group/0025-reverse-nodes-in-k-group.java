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

    public ListNode findKthNode(ListNode temp, int k) {
        k = k - 1;
        while (temp != null && k > 0) {
            temp = temp.next;
            k--;
        }
        return temp;
    }

    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null)
            return head;

        ListNode newHead = reverseList(head.next);
        ListNode front = head.next;

        head.next = null;
        front.next = head;

        return newHead;
    }

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode temp = head;
        ListNode prevNode = null;

        while (temp != null) {

            ListNode kthNode = findKthNode(temp, k);

            if (kthNode == null) {
                if (prevNode != null)
                    prevNode.next = temp;
                break;
            }

            ListNode nextNode = kthNode.next;
            kthNode.next = null;

            ListNode newHead = reverseList(temp);

            if (temp == head) {
                head = newHead;
            } else {
                prevNode.next = newHead;
            }

            prevNode = temp;
            temp = nextNode;
        }

        return head;
    }
}
