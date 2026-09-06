package GFG.LinkedList_II.DoublyLinkedList;

public class GFG_reverse_doublyLL extends DLL {
    public Node reverse3pointers(){
        Node curr=head;
        Node forw=null;
        Node prev=null;
        while(curr!=null){
            forw=curr.next;
            curr.next=prev;curr.prev=forw;  //todo- ONLY 1 MODIFICATION
            prev=curr;
            curr=forw;
        }
        return prev;
    }
    public Node reverse2pointers(){
        if(head.next==null) return head;
        Node curr=head;
        Node temp=null;
        while(curr!=null){
            temp=curr.prev;  //temp ko curr ke prev pe lejao
            curr.prev=curr.next; //curr ke prev ko kaat ke curr ke next ke saath connect krdo
            curr.next=temp; //ab joh original curr ka next tha usse kaat ke temp pe lejao
            curr=curr.prev; //ab curr ko uske prev i.e RIGHT WALE SIDE shift krdo. i.e aage
        }
        return temp.prev;

    }
}
