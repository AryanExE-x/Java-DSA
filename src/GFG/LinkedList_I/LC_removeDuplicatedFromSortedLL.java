package GFG.LinkedList_I;

public class LC_removeDuplicatedFromSortedLL {
    public Node removeDuplicates(Node head){
        Node i = head;
        Node j = head;
        if(head==null) return null; //null pointer exception error (null.next = null; at last)
        while(j!=null){
            if(i.val == j.val) j = j.next; //we dont connect, we skip and move ahead
            else{
                i.next= j; //connect i next element with j's node
                i=j; //move i to j
            }
        }
        i.next = j; //when j becomes null loop stops. j==null then i.next=null. which means list ends
        return head;
    }
}
