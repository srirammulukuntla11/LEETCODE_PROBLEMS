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
    public int getDecimalValue(ListNode head) {
        ListNode temp = head;
        StringBuilder bin_value = new StringBuilder();
        while(temp != null)
        {
            bin_value.append(temp.val);
            temp = temp.next;
        }
        
        String b_val = String.valueOf(bin_value);
        int dec_value = Integer.parseInt(bin_value.toString(),2);
        return dec_value; 
    }
}