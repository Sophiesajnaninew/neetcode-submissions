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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode merged = new ListNode(); 
        if (list1 == null && list2 == null) {
            return null; 
        }
        else if (list1 == null) {
            return list2; 
        }
        else if (list2 == null) {
            return list1; 
        }
    
        if (list1.val < list2.val) {
            merged = list1; 
            merged.next = mergeTwoLists(list1.next, list2); 
        }
        else {
            merged = list2; 
            merged.next = mergeTwoLists(list2.next, list1); 
        }
        return merged; 

    }
}