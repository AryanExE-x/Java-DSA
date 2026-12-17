import java.util.Stack;

public class sudoku{
    public static void main(String[] args) {
        System.out.println("Hello World");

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