package GFG.LinkedList_II;

public class GFG_deletion_and_reverse_in_circularLL {
    public Node reverseCircular(Node head){
        //circular ko normal linkedlist banao fir reverse kro aur wapis se circular bana do
        Node tail=head;
        while(tail.next!=head){
            tail=tail.next;
        }
        tail.next=null;

        reverseNormal(head);
        head.next=tail;
        return tail;
    }
    public void reverseNormal(Node head){
        Node prev=null;
        Node curr=head;
        Node forw=null;
        while(curr!=null){
            forw=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forw;
        }
    }
    public Node deleteNode(Node head,int key){
        Node tail=head;
        while(tail.next!=head){
            tail=tail.next;
        }
        tail.next=null; //make circular linekdlist into normal ll

        Node temp = head;
        while(temp!=null){
            if(head.val==key) return head.next;
            if(temp.next.val==key){
                temp.next=temp.next.next;
            }
            temp=temp.next;
        }
        return head;
    }
}
