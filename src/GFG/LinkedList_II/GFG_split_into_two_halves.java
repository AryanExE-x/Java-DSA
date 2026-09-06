package GFG.LinkedList_II;

public class GFG_split_into_two_halves {
    //split in two halves
    //loop till fast.next!=null for odd cases && fast.next.next!=null for even cases
    //slow as slow.next;
    //fast as fast.next.next;
    //mark slow.next as b. Node b = slow.next
    //slow.next=head loop it into 1st half;
    //fast.next.next=b   head of 2nd half
    //return both
    public Node[] split(Node head){
        Node fast=head;
        Node slow=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node head2=slow.next;
        slow.next=head;

        if(fast.next==null){ //in case of its odd
            fast.next=head2;
        }
        else fast.next.next=head2; //if not odd then it must be even
        return new Node[]{head,head2};

    }
}
