package GFG.LinkedList_II.DoublyLinkedList;
//!!HARD LEETCODE QUESTION
//!****VERY GOOD QUESTION
public class LC_138_copyListWIthRandomPointer {
    //todo- method INTERWEAVE THE NODES. WE CAN DO WITH HASHMAP ALSO
    //step 1- creating deep copy without random connections
    //step 2- alternatively connect both ll
    //t@dummy. t ka next krdo t1. t1 ko aage badha do t ko aage badha do
    //t ka next krdo t2. t2 ko oaage badha do t ko aage badha do..and so on...
    //t2 null pe jaye toh loop todna
    //step 3- assigning random pointers
    //t1 aur t2 ko do do se badhao aage. OR do t1=t2.next and t2=t1.next SAME THING
    //step 4- splitting the combined list
    //t1 ko dummy1 pe dalo t2 ko dummy2 aur ek t joh combined list ko traverse krega
    //t1 ka next hojayega t. t ko aage badhao. t1 ko aage badhao
    //t2 ka next hojayega t. t ko aage badhao. t2 ko aage badhao and REPEAT
    // TILL t null pe ajaye aur t1.next null pe ajaye
    private static class Node {
        int val;
        Node next;
        Node random;

        Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    private Node deepCopy(Node head1){
        Node temp1=head1;
        Node head2 = new Node(-1);
        Node temp2=head2;
        while(temp1!=null){ //deep copy
            Node t = new Node(temp1.val);
            temp2.next=t;
            temp2=temp2.next;
            temp1=temp1.next;
        }
        return head2.next;
    }
    private void merge(Node head1,Node head2){
        Node dummy = new Node(-1);
        Node temp=dummy;
        Node temp1=head1;
        Node temp2=head2;
        while(temp2!=null){
            temp.next=temp1;
            temp1=temp1.next;
            temp=temp.next;

            temp.next=temp2;
            temp2=temp2.next;
            temp=temp.next;
        }
    }
    private void randomConnections(Node head1, Node head2){
        Node temp1=head1;
        Node temp2=head2;
        while(temp1!=null && temp2!=null){
            if(temp1.random==null) temp2.random=null;
            else temp2.random=temp1.random.next;
            temp1=temp1.next.next;
            if(temp2.next!=null) temp2=temp2.next.next;
        }
    }
    private void split(Node head1){
        Node dummy1= new Node(-1);
        Node temp1=dummy1;
        Node dummy2= new Node(-1);
        Node temp2=dummy2;
        Node temp=head1; //merged list pe traverse kr rha h
        while(temp!=null){
            temp1.next=temp;
            temp=temp.next;
            temp1=temp1.next;

            temp2.next=temp;
            temp=temp.next;
            temp2=temp2.next;
        }
        temp1.next=null; //*last element connected h t2 ke last element se so break it using this
    }
    private Node randomCopy(Node head1){
        //step1- creating deep copy without random pointers
        Node head2 = deepCopy(head1);
        //step2- alternatively connecting lists
        merge(head1,head2);
        //step3- assigning random connections
        randomConnections(head1,head2);
        //step4- split the lists
        split(head1);
        return head2; //deep copy return kro
    }
    //todo-- TIME COMPLEXITY O(n)
    // AUXILIARY SPACE O(1) BCOZ IT WAS MENTIONED IN THE Q TO CREATE A DEEP COPY


}
