package GFG.LinkedList_II.DoublyLinkedList;

class DLL extends Node {
    Node head;
    Node tail;
    int size;
    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head==null) head=tail=temp;
        else{
            temp.next=head;
            head.prev=temp;
            head=temp;
        }
        size++;
    }
    void insertAtTail(int val){
        Node temp = new Node(val);
        if(head==null) head=tail=temp;
        else{
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
        }
        size++;
    }
    void deleteAtHead(){
        if(size==0){
            System.out.println("List is empty");
            return;
        }
        if(size==1) head=tail=null;
        else{
        //HEAD KE PREV KO NULL BANANA HAI
        head=head.next;
        head.prev=null;
        }
        size--;
    }
    void deleteAtTail(){
        if(size==0){
            System.out.println("List is empty");
            return;
        }
        if(size==1) head=tail=null;
        else{
        //TAIL KE NEXT KO NULL BANANA HAI
        tail=tail.prev;
        tail.next=null;
        }
        size--;
    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val + " ");
            temp=temp.next;
        }
        System.out.println();
    }
    void displayReverse(){
        Node temp = tail;
        while(temp!=null){
            System.out.print(temp.val + " ");
            temp=temp.prev;
        }
        System.out.println();
    }
    void insertAtIdx(int idx,int val){
        if(idx<0 || idx>size){
            System.out.println("Invalid index");
            return;
        }
        if(size==1){
            insertAtHead(val);
            return;
        }
        Node value = new Node(val);
        Node slow=head;
        int i=1;
        while(i<=idx-1){
            slow=slow.next;
            i++;
        }
        //break kro slow ko le jake. uske next element ko mark krke save kro
        Node temp = slow.next; //mark it
        slow.next=value;        //first half ke tail ke next ko value se connect kro
        value.prev=slow;        //value ke prev ko 1st tail se connect kro
        value.next=temp;        //value ke next ko marked temp se conenct kro
        temp=prev=value;        //temp ke prev ko value se  connect kro
        size++;
    }
    void deleteAtIdx(int idx){
        Node temp=head;
        int i=1;
        while(i<=idx-1){
            temp=temp.next;
            i++;
        }
        Node a = temp;
        Node valueToDel= temp.next;
        Node b = temp.next.next;
        temp.next=b;
        valueToDel.next=null; //optional
        valueToDel.prev=null; //optional
        b.prev=a;
        size--;
    }

}
public class DoublyLinkedListClass{
    public static void main(String[] args){
        DLL list = new DLL();
        list.insertAtHead(10);list.insertAtHead(11);list.insertAtHead(12);list.insertAtHead(13);
        list.insertAtTail(16);list.insertAtTail(19);
        list.display();
        list.displayReverse();
        list.deleteAtHead();
        list.display();
        list.deleteAtTail();
        list.displayReverse();
        list.display();
        list.insertAtIdx(1,100);
        list.display();
        list.deleteAtIdx(2);
        list.display();


    }
}
