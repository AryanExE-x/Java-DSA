package GFG.LinkedList_II;

import java.util.ArrayList;

//make an arraylist and add all the nodes to it
//check the indexing since its 1's indexing not 0's indexing.
//swap the elements from left to right
//connect all the nodes. and connect the last node to null
public class LC_92_reverseLinkedListII {
    public Node reverseBetween(Node head, int left,int right){
        ArrayList<Node> arr = new ArrayList<>();
        Node temp = head;
        while(temp!=null){
            arr.add(temp);
            temp=temp.next;
        }

        //since left and right are positions not indexes
        int i = left-1;
        int j = right-1;
        while(i<j){  //using two pointer method
            Node temp1=arr.get(i);
            Node temp2=arr.get(j);
            arr.set(i,temp2);
            arr.set(j,temp1);
            i++; j--; //swap all the elements between i and j
        }

        for(i=0;i<arr.size();i++){
            if(i==arr.size()-1){
                arr.get(i).next=null;
            }
            arr.get(i).next=arr.get(i+1);
        }
        return arr.get(0);
    }
}
