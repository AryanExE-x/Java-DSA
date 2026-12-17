package GFG.STACKS;

class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
    Node(){
    }
}
class MyStack{
    Node head;
    int len;
    int peek(){
        if(head==null){
            System.out.println("Stack is empty");
            return -1;
        }
        return head.val;
    }
    int pop() throws Exception { //delete at head
        if(head==null){
            throw new Exception("Stack Underflow error");
        }
        int x = head.val;
        head=head.next;
        len--;
        return x;
    }
    void push(int el){ //add at head
        Node temp = new Node(el);
        if(len==0) head=temp    ;
        else {
            temp.next = head;
            head = temp;
        }
        len++;
    }
    int size(){
        return len;
    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val + " ");
            temp=temp.next;
        }
        System.out.println();
    }
}

public class LL_ImplementationOfStack {
    public static void main(String[] args) throws Exception{
        MyStack st = new MyStack();
        st.pop();
        st.push(10); st.push(20); st.push(30);
        st.display();
        st.pop();
        st.display();

    }
}
