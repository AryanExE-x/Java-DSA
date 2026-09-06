package GFG.LinkedList_II;

public class LC_206_reverseLinkedListRec {
    public Node reverseRecursion(Node head){
        if(head==null) return head;
        if(head.next==null) return head; //base case- agar single node hai toh return krdo
        Node a = head.next; // head->a@x->y->z

        //* ab todo aur head ko null pe point krdiya
        head.next=null; // null<-head   a@x->y->z

        Node b = reverseRecursion(a); //!MAGIC. TOOTEGA TOOTEGA AUR REVERSE HOTE JAYEGA
        a.next=head; // connect back with head
        return b;
    }
}
