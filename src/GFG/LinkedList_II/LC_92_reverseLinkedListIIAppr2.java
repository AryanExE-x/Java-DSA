package GFG.LinkedList_II;
//ek dummy node bana ke head se connect krdo
//humesha 3 parts mein break krenge ll ko
//left-1 times loop chalaunga aur temp ko le aao aage left-1 times aage
//mark it as tail1 and uske next ko head2 AND BREAK IT
//now temp ko head2 pe le jao and loop again for right-left times
// OR temp ko dummy pe le jao and right times loop chalado
//break it again
//mark it as tail2 and uske next ko head3
//tail 1 ka next null kardo tail2 ka next bhi null krdo so that it BREAKS
//reverse head2 to tail2
// tail1 ko connect with tail2. head2 connect with head3


public class LC_92_reverseLinkedListIIAppr2 {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        dummy.next=head;
        for(int i=1;i<=left-1;i++){ //loop chalao left-1 times fir tod dena
            temp=temp.next;
        }
        ListNode tail1=temp;  //mark it
        ListNode head2=tail1.next; //mark it
        //!tail1.next=null;   BREAK
        // WE CANT BREAK IT RN SINCE WE ARE ITERATING TEMP FROM DUMMY.
        // WE CAN BREAK IT IN CASE WE ARE RUNNING THE FOR LOOP FROM HEAD2 TO RIGHT-LEFT;

        temp=dummy; //temp ko starting position pe lejao and again loop chalao
        for(int i=1;i<=right;i++){ //ab right times chalao fir tod do
            temp=temp.next;
        }
        ListNode tail2=temp;  //mark it
        ListNode head3=tail2.next;  //mark it
        tail2.next=null;//*BREAK

        reverse(head2); //reverse the sublist

        tail1.next=tail2; //now attach the nodes
        head2.next=head3; //attach the second half with the third half
        return dummy.next; //return the head;
    }
    public void reverse(ListNode head){
        ListNode prev= null;
        ListNode curr=head;
        ListNode forw= null;
        while(curr!=null){
            forw=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forw;
        }
        //no need of Node return type we can use void and reverse it
    }
}
