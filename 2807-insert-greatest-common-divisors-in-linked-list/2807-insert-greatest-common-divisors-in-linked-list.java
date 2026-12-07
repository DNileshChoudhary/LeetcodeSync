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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if(head==null || head.next==null)   return head ; 
        ListNode tem = head ; 
        while(tem.next!=null)
        {
            int gcd = gcd(tem.val,tem.next.val);
            ListNode node = new ListNode(gcd);
            node.next = tem.next ; 
            tem.next = node ; 
            tem = tem.next.next ; 
        }
        return head ; 
    }
    private static int gcd(int a , int b)
    {
        if(b==0)    return a ; 
        return gcd(b,a%b);
    }
}