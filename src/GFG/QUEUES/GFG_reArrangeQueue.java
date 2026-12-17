package GFG.QUEUES;
import java.util.*;
public class GFG_reArrangeQueue { 
    //1 2 3 4 5 6
    //1 5 2 6 3 4
    public static Queue<Integer> reArrange(Queue<Integer> q){ //with using another queue. extra space O(n)
    //TODO:
    //pehle aadhe elements ko front se nikaalke doosre queue mein daalo= q2
    //q2 se ek nikaal ke q mein daala
    //ek baar q.add(q.remove())
    //q2 se ek nikaal ke q mein daala
    //ek baar q.add(q.remove())
    //repeat till q2.size()>0
    //make sure q1 ka last element remove add ho. no 
        Queue<Integer> q2 = new LinkedList<>();
        int n = q.size();
        for(int i=1;i<=n/2;i++){
            q2.add(q.remove());
        }
        while(q2.size()>0){
            q.add(q2.remove());
            q.add(q.remove());
        }
        return q;
        
    }
    public static Queue<Integer> reArrange2(Queue<Integer> q){
        //TODO:
        //queue ke first n/2 elements ko stack mein daldo
        //ab unko queue ke rear mein daaldo
        //put first n/2 elements from queue to stack again
        //IMP--- one element stack se queue mein, one element queue add remove
        //reverse the queue using stack
        //queue se stack mein daalo. stack se wapis queue mein daaldo reverse hojayega
        Stack <Integer> st = new Stack<>();
        int n = st.size();
        for(int i=1;i<=n/2;i++){
            st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        for(int i=1;i<=n/2;i++){
            st.push(q.remove());
        }
        //re-arrangement ab start hogi
        while(st.size()>0){
            q.add(st.pop());
            q.add(q.remove());
        }
        //reverse the queue using stack
        while(q.size()>0){
            st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        return q;
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1); q.add(2); q.add(3); q.add(4); q.add(5); q.add(6); q.add(7); q.add(8);
        System.out.println(q);
        System.out.println(reArrange(q));
        System.out.println(reArrange2(q));
    }
    
}
