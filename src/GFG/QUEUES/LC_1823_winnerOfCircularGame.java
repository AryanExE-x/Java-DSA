package GFG.QUEUES;

import java.util.LinkedList;
import java.util.Queue;
//OPTIMIZE: TC- O(k*n-1)==O(k*n) AS- O(n) 
public class LC_1823_winnerOfCircularGame {
    public int findTheWinner(int n, int k) {

        //k-1 remove and add in queue 
        //remove 
        //repeat till queue size is 1 and return that WINNER

        Queue<Integer> q = new LinkedList<>();
        for(int i=1;i<=n;i++){  
            q.add(i);
        }
        while(q.size()>1){ //n-1
            for(int i=1;i<=k-1;i++){ //k-1 remove and add
                q.add(q.remove());
            }
            q.remove(); //kth remove
        }
        return q.peek();

    } 
}
