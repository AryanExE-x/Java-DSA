package GFG.LinkedList_II;
//!HARD LEETCODE QUESTION
//!INTERVIEW LEETCODE QUESTION
//? 1-2-3-4-5
//* 2 part mein todo 1-2-3  4-5
//* 2nd half ko reverse karo  1-2-3  5-4
//* zig zag merge karo first list ke element ko second half se.
//* fir second half ke next ko first ke next se and so on..
//* 1-5-2-4-3
public class LC_143_reorderList {
    public void reorderList(ListNode head) { // 1->2->3->4->5->null
        if(head==null || head.next==null) return;
        ListNode slow = head;
        ListNode fast = head;
        //find middle point
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode curr = slow.next;
        slow.next=null; //break the linkedlist into two parts
        //1->2->3->null    4->5->null

        //now reverse the 2nd half of the list 5->4->null
        ListNode prev = null;
        ListNode forward=null;
        while(curr!=null){
            forward=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forward;
        }

        //merge two halves
        ListNode first=head;
        ListNode second=prev;
        while(second!=null){ //either second half will be <= first half
            //less for odd case, equal for even half case
            ListNode temp1=first.next;
            ListNode temp2=second.next;
            first.next=second;
            second.next=temp1;
            first=temp1;
            second=temp2;
        }

    }
}
