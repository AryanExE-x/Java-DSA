package GFG.QUEUES;
import java.util.LinkedList;
import java.util.Queue;
public class basics {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(19);
        q.add(20);
        q.add(21);
        System.out.println(q+ " peek element-> " + q.peek());
        q.remove();
        System.out.println(q + " size-> " + q.size());
        System.out.println(q.remove() + " <- removed element, queue->  " + q);
        QueueUtilities.addAtIndex(q, 0, 10);
        QueueUtilities.addAtIndex(q, 0, 110);
        QueueUtilities.addAtIndex(q, 0, 1022);
        QueueUtilities.addAtIndex(q, 0, 622);
        QueueUtilities.addAtIndex(q, 0, 561);
        QueueUtilities.display(q);
        QueueUtilities.removeAtIndex(q, 2);
        QueueUtilities.display(q);
        reverseQueue.reverse(q);
        QueueUtilities.display(q);
        reverseFirstKelementsQueue.reverseFirstK(q, 2);
        QueueUtilities.display(q);

    
    }
}
