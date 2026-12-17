package GFG.STACKS;
import java.util.*;
public class LC_20_valid_parentheses {
    //start pushing left counterpart   {[(
    //jaise hi right counterpart aaye   )]}
    //check last element uska left counterpart hai ya nhi
    //if yes, pop krdo aur nikaal do un dono pair ko OTHERWISE RETURN FALSE; i.e not balanced
    //check for the next
    //when string ends check if the stack is empty
    //if its empty, then its balanced parentheses
    public static void main(String[] args){

    }
    public static boolean isBalanced(String s){
        int n = s.length();
        if(n % 2==1) return false; //odd length
        
        Stack<Character> st = new Stack<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                st.push(ch);
            }
            else{ //ch closing bracket hua toh
                if(st.size()==0) return false;
                char top = st.peek();
        
                if(sameStyle(top,ch)){
                    st.pop();

                }

                else return false;
            }
        }
        return (st.size()==0); //return true
    }

    public static boolean sameStyle(char a, char b) {
        if(a=='(' && b==')') return true;
        if(a=='[' && b==']') return true;
        if(a=='{' && b=='}') return true;
        return false;
    }
}
