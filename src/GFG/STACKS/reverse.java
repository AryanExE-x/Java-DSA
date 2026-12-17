package GFG.STACKS;
import java.util.Stack;

public class reverse {
    //*method 1-    3 stacks ka use kro
    //2nd mein dalo push pop  //reverse hojayegi
    //3rd mein daalo //wapis original banjayegi
    //1st mein wapis daaldo //reverse hojayegi firse
    public static void main(String[] args){

        Stack<String> st1 = new Stack<>();
        st1.push("aryan");
        st1.push("abhinav");
        st1.push("harshit");
        st1.push("medhansh");
        st1.push("agrim");
        st1.push("ekansh");
        System.out.println("stack 1 ->"  + st1);
        //!REVERSING A STACK USING 3 STACKS
        Stack<String> st2= new Stack<>();
        Stack<String> st3= new Stack<>();
        while(st1.size()>0){
            String top=st1.pop();
            st2.push(top);
        }
        System.out.println("stack 2 ->"  + st2);
        while(st2.size()>0){
            String top=st2.pop();
            st3.push(top);
        }
        System.out.println("stack 3 ->"  + st3);
        while(st3.size()>0){
            String top=st3.pop();
            st1.push(top);
        }
        System.out.println("stack 1 reversed ->"  + st1);

    }
    //*method-2  arrays ka use kro

    //*method-3 linkedlist
    //pop- deleteAtHead
    //push- insertAtHead
    //peak- head.val
}
