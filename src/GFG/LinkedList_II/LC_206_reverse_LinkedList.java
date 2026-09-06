package GFG.LinkedList_II;

import java.util.ArrayList;

public class LC_206_reverse_LinkedList {
    public ListNode reverseList(ListNode head) {
        ListNode temp= head;
        ArrayList<ListNode> arr = new ArrayList<>();
        if(head==null) return null; //for indexoutofboundexception error
        while(temp!=null){
            arr.add(temp);  //adding all the "NODES" not the VALUES
            temp=temp.next;
        }
        int n = arr.size();
        for(int i=n-1;i>=1;i--){
            ListNode temp1 = arr.get(i);
            ListNode temp2 = arr.get(i-1);
            temp1.next=temp2;
        }
        arr.get(0).next=null;
        return arr.get(n-1);
//        *TIME COMPLEXITY- O(n)
//        *AUXILIARY SPACE O(n)
    }
    //TODO THIS ONE APPROACH IS THE BEST. "PREV CURRENT FORWARD"
    public Node reverseList(Node head){
        //*STEP1- current ko head pe rakho and forward aur pev ko null pe "p@(NULL)@f  c->x->y->z"
        //*STEP2- forward ko current.next pe rakho. AND MAKE SURE WE LOOSE NO NODE. "use pointers"
        //*STEP3- fir current.next ko prev pe rakho.  "p@(NULL)<-c  f->x->y->z"
        //*STEP4- ab teeno ko aage kardo. "NULL<-p   c,f->x->y->z"
        //*pehle prev ko le aao current pe aur current ko le aao forward pe

        //?prev aur forward ko null pe rakho aur current ko head pe
        //?forward ko rakh do current ke next pe
        //?current ko tod ke previous pe rakhdo
        //?ab previous ko leke ao current pe aur current ko forward pe and REPEAT THE PROCESS
        Node prev = null;
        Node current = head;
        Node forward = null;
        while(current!=null){ //!THREE POINTER APPROACH---- ITERATIVE WAY
            forward=current.next;
            current.next=prev;  //connection change kiya tod ke prev ke saath connect
            prev=current;
            current=forward;
        }
        return prev;
//        *TIME COMPLEXITY- O(n)
//        *AUXILIARY SPACE - none
    }
}
