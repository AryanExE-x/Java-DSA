package GFG.STACKS;

import java.util.Stack;
//TC-> O(n)
public class GFG_celebrityProblem {
    public int celebrity(int[][] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            st.push(i);
        }
        while(st.size()>1){
            int a = st.pop();
            int b = st.pop();
            boolean aFlag=true;
            boolean bFlag=true;
            if(arr[a][b]==1){  //a b ko jaanta hai. i.e-> a toh celeb nhi hua
                aFlag=false;
            }
            else{ //arr[a][b]==0 a b ko nhi jaanta hai. i.e-> b celeb nhi hua
                bFlag=false;
            }
            if(arr[b][a]==1){  //b a ko jaanta hai. i.e-> b toh celeb nhi hua
                bFlag=false;
            }
            else{ //arr[b][a]==0 b a ko nhi jaanta hai. i.e-> a celeb nhi hua
                aFlag=false;
            }
            if(aFlag) st.push(a);
            if(bFlag) st.push(b);
        }
        if(st.isEmpty()) return -1;
        int celeb = st.pop();
        for(int j=0;j<n;j++){
            if(j==celeb) continue;  //i = j wale cases. khud ko koi kaise jaan skta hai bhai mere. diagonals of the matrix
            if(arr[celeb][j]==1) return -1; //agar celeb kisi ko jaanta hua return -1
        }
        for(int i=0;i<n;j++){
            if(i==celeb) continue;  //i = j . diagonals of the matrix
            if(arr[i][celeb]==0) return -1; //agar koi (i) celeb ko nhi jaanta hua return -1
        }
    }
}
