package GFG.LinkedList_II;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class LC_234_palindromeLinkedList { //! REQUIRES EXTRA SPACE O(N)
    public boolean palindrome(Node head){
        Node temp = head;
        ArrayList<Integer> arr = new ArrayList<>();
        while(temp!=null){
            arr.add(temp.val);
            temp=temp.next;
        }
        int i=0;
        int j=arr.size()-1;
        while(i<j){
//            int a = arr.get(i);
//            int b = arr.get(j);
//            if(a!=b) return false;

            if(!arr.get(i).equals(arr.get(j))) return false;
            //? ArrayList<Integer> holds Integer objects. when comparing using!=.
            //? it compares object references, not values.
            //? therefore we cant use arr.get(i)!=arr.get(j)
        }
        return true;
    }
}
