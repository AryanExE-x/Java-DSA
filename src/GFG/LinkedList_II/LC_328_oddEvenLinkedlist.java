package GFG.LinkedList_II;
//* LINKEDLIST LOOKS LIKE THIS
//TODO [1]->[2]->[3]->[4] ODD AND EVEN POSITIONS AS NUMBERS
//*SO WE TAKE COUNT AS 1 INITIALLY SINCE WE WANT ODD POSn FIRST
//*IF ITS ODD ADD TO TEMP1 AND FOR EVEN ADD TO TEMP2
//*AND INCREMENT COUNT IN EACH ITERATION
//*CONNECT BOTH TEMP NODES AND RETURN DUMMY.NEXT
public class LC_328_oddEvenLinkedlist {
    public ListNode oddEvenList(ListNode head) {
        ListNode temp = head;
        ListNode dummy1 = new ListNode(-1);
        ListNode dummy2 = new ListNode(-1);
        ListNode temp1=dummy1;
        ListNode temp2=dummy2;
        int count =1;
        while(temp!=null){
            if(count%2!=0){  //odd positions first since first node is ODD
                temp1.next=temp;
                temp1=temp1.next;
            }
            else{ //count%2==0 even positions first, [1]->[2]->[3] positions
                temp2.next=temp;
                temp2=temp2.next;
            }
            temp=temp.next;
            count++;
        }
        temp1.next=dummy2.next;
        temp2.next=null;
        return dummy1.next;

    }
}
