package GFG.LinkedList_I;

public class LC_142_linkedListCycleII {
    public Node detectCycle(Node head) {
        Node slow = head;
        Node fast= head;
        int index=0;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast=fast.next.next;

            if(slow==fast){
                Node temp = head;
                while(temp!=slow){
                    slow=slow.next;
                    temp=temp.next;
                }
                return temp;
            }
        }
        return null;
    }
}
