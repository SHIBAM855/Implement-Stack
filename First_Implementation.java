package Stack;

import java.util.Stack;

public class First_Implementation {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        Stack<Integer>copy=new Stack<>();
        st.push(12);st.push(32);
        st.push(23);st.push(45);

       
        while(!st.isEmpty()){
           copy.push(st.pop());
            //System.out.println(st.pop());
        }
        System.out.println(copy);
    }
}
