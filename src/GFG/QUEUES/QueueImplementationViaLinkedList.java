package GFG.QUEUES;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
class MyQueue{
    Node head;
    Node tail;
    int size;
    void add(int val){
        Node temp = new Node(val);
        if(size==0) head=tail=temp;
        else{
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    int remove() throws Exception{
        if(size==0){
            throw new Exception ("Error. Cant remove from empty Queue");
        }
        int front=head.val;
        head=head.next;
        size--;
        return front;
    }
    int peek() throws Exception{
        if(size==0){
            throw new Exception ("Empty Queue");
        }
        return head.val;
    }
    void display(){
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.val + " ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class QueueImplementationViaLinkedList {
    public static void main(String[] args) throws Exception {
        MyQueue q = new MyQueue();
        q.add(10); q.add(20); q.add(30); q.add(40);
        q.display();
        System.out.println(q.remove());
        q.display();
    }
}
