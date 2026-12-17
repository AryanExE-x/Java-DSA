package GFG.QUEUES;

import java.util.LinkedList;
import java.util.Queue;

public class traversal_add_remove_anyPosition {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(19);
        q.add(20);
        q.add(21);
        q.add(22);
        q.add(23);
        int n = q.size();

//"traversal in a queue"
        for(int i=0;i<n;i++){
            System.out.print(q.peek() + " ");
            q.add(q.remove()); //nikaal ke wapis daaldo LILO, FIFO
        }System.out.println("\n");

//"add at any position" 

        //jis index pe add karna hai loop ko utni baar chalao
        //remove and add karo 
        //add the element at the position
        //fir loop ko remaining times chalao remove and add krke
        System.out.println("This is the queue " + q);
        
        //add (60,3) at 3rd index
        for(int i=0;i<3;i++){
            q.add(q.remove());
        }
        q.add(60);
        for(int i=0;i<n-3;i++){
            q.add(q.remove());
        }
        System.out.println("The final queue after adding " + q);
        n=q.size();
        
//"peek at any index"
        //eg peek at 3rd index
        for(int i=0;i<3;i++){
            q.add(q.remove());
        }
        System.out.println("peek 3rd index element which is-> " + q.peek());
        for(int i=0;i<n-3;i++){
            q.add(q.remove());
        }
        System.out.println("This is the queue " + q);
        
//"remove at index"
        //eg remove(2) 2nd index
        
        for(int i=0;i<2;i++){
            q.add(q.remove());
        }
        q.remove();
        n=q.size();
        for(int i=0;i<n-2;i++){
            q.add(q.remove());
        }
        System.out.println("This is the queue after removing  2nd index (21) -> " + q);

    }
}
