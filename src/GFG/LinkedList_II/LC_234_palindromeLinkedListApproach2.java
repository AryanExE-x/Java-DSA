package GFG.LinkedList_II;
//! NO EXTRA SPACE REQUIRED
public class LC_234_palindromeLinkedListApproach2 {
    public boolean isPalindrome(Node head){  // 1->2->3->2->1
        Node slow = head;
        Node fast = head;
        while(fast.next!=null && fast.next.next!=null){ //*first case for odd, second for even LL
            slow=slow.next;
            fast=fast.next.next;
        }
        Node head2=slow.next; //*tod do 2 parts mein aur head2 ko point krdo uske head pe
        slow.next=null; //*first ll tod diya aur null pe daal diya tail of 1st ll
        //?   1->2->3  2->1
        head2=reverse(head2);
        //?   1->2->3  1->2

        Node i = head;
        Node j = head2;
        while (j!=null){ //j will either be equal to i or less than i. since beech se break hori
            //even case mein equal halves honge odd case mein kam elements honge in j
            if(i.val!=j.val) return false;
            i=i.next;
            j=j.next;
        }
        return true;
    }
    public Node reverse(Node head){
        Node curr=head;
        Node prev=null;
        Node forw=null;
        while(curr!=null){
            forw=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forw;
        }
        return prev;
    }
}
