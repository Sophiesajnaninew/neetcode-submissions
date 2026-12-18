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
    public ListNode reverseList(ListNode head) {
        ListNode reversed = new ListNode(); 
        // for reversing to go through and put it in a stack first: 
        Stack<Integer> s = new Stack <>(); 
        ListNode curr = head; // temp POINTER
        if (head == null) {
          return head;   
        }
        while (curr != null) {
            // do our operation: 
            s.push(curr.val); 
            curr = curr.next; 
        }
        ListNode tail = reversed; 
        tail.val = s.pop(); 
        while (!s.isEmpty()) {
            tail.next = new ListNode(s.pop());
            tail = tail.next; 
        }
        return reversed; 
    }
}
