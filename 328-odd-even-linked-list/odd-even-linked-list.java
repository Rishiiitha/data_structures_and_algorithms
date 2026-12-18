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
        if(head==null || head.next==null || head.next.next==null)return head;
        ListNode st=head.next.next;
        ListNode temp=head.next;
        head.next=head.next.next;
        ListNode odd=temp;
        while(st!=null && st.next!=null){
            temp.next=st.next;
            st.next=st.next.next;
            temp=temp.next;
            if(st.next==null)break;
            st=st.next;
        }
        temp.next=null;
        st.next=odd;
        return head;
    }
}