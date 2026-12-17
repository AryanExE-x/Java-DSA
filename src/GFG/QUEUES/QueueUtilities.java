package GFG.QUEUES;
import java.util.*;
public class QueueUtilities {
    public static void display(Queue<Integer> q){
        int n = q.size();
        for(int i=0;i<n;i++){
            System.out.print(q.peek() + " ");
            q.add(q.remove());
        }
        System.out.println();
    }
    public static void addAtIndex(Queue<Integer> q,int idx,int val){
        if(idx<0 || idx>q.size()){
            System.out.println("Invalid index");
            return;
        }
        int size=q.size();
        for(int i=0;i<idx;i++){
            q.add(q.remove());
        }
        q.add(val);
        for(int i=0;i<size-idx;i++){
            q.add(q.remove());
        }
    }
    public static void removeAtIndex(Queue<Integer> q,int idx){
        int size = q.size();
        for(int i=0;i<idx;i++){
            q.add(q.remove());
        }
        q.remove();
        for(int i=0;i<size-idx;i++){
            q.add(q.remove());
        }
    }
}
