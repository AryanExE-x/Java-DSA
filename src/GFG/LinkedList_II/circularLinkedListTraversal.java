package GFG.LinkedList_II;

public class circularLinkedListTraversal {
    public void traversingCircularLinkedlist(Node head){
        Node temp = head;
        while(temp.next!=head){
            System.out.println(temp.val);
            temp=temp.next;
        } //this will break at the last element since it checks if the next element is head
        // i.e if its a circular linkedlist. then it breaks the loop
        System.out.println(temp.val); //for last element
    }
    public void traversingCircularLinkedlis2(Node head){
        Node temp = head.next;
        System.out.println(head.val);
        while(temp!=head){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }
}
