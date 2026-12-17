package GFG.STACKS;
//ek ek karke push karo
//aur node next pe leke jaate jaao
//jaise hi ek bada node ajaye from previous
//ek while loop laga ke check karo aur pop krdo sabko joh usse chote hai
//again move to next node
//jab khatam hojaye linkedlist
//ek nulll pe temp ko rakhdo
//now pop krte jao uska next temp ko banao aur temp ko uss node pe lejao and repeat till the size of stack is 0
//  while(temp!=null){
//             if(st.size()==0) st.push(temp);
//             else if (temp.val<=st.peek().val) st.push(temp);  //linkedlist ki value choti hai stack ke elements se
//             else { //ll ki value badi nikli stack ke last elements se
//                 while(st.size()>0 && st.peek().val<temp.val){ 
//                         st.pop();
//                 }
//                 st.push(temp); //ab temp ki woh value daal do stack mein
//             }
//         }

import java.util.*; 

public class LC_2487_removeNodesFromLL {
    public ListNode removeNodes(ListNode head){
        Stack<ListNode> st = new Stack<>();
        ListNode temp = head;
        while(temp!=null){
            while(st.size()>0 && st.peek().val<=temp.val)
                st.pop();
            st.push(temp);
            temp=temp.next;
        }
        
        //now temp is at null
        
        while(!st.isEmpty()){
            ListNode top = st.pop();
            top.next=temp;
            temp=top;
        }
        return temp;
    }   

}
