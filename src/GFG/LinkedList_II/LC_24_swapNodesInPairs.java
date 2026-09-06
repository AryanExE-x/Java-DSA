package GFG.LinkedList_II;
//***********************IMPORTANT**********************
//!HARD LEETCODE QUESTION
public class LC_24_swapNodesInPairs {
    //!three pointer approach
    //c@dummyNode   a -> b -> - > ...
    //c ka next krdiya connect b se
    //a ka next krdiya connect b k next se
    //b ka next krdo connect a se
    //c ko le ke aagya a pe
    //a ko a.next pe le gya
    //b ko legya a.next pe
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode dummy = new ListNode(-1);
        ListNode a = head;
        ListNode b = head.next;
        ListNode c = dummy;
        while(a!=null && b!=null){
            c.next=b;
            a.next=b.next;
            b.next=a;
            c=a;
            a=a.next;
            if(a!=null) b=a.next;
        }
        return dummy.next;
    }
}
