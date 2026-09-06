package GFG.LinkedList_I;

public class LC_19_removeNthNodeFromEnd {
    public Node removeNthFromEnd(Node head, int n) {
        Node fast = head;
        Node slow = head;
        for(int i=1;i<=n;i++){
            fast=fast.next;
        }

        if(fast==null){ //iterate krte krte if it reaches null. remove first element
            return head.next; //removes first element and returns from 2nd element as head
        }

        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return head;
    }
}
