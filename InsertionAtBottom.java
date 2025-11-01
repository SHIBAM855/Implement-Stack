package Stack;

import java.util.Stack;

public class InsertionAtBottom {
    public static void main(String[] args) {

        Stack<Integer>st=new Stack<>();
        st.push(23);
        st.push(12);
        st.push(43);
        st.push(54);

        System.out.println(st);
        Stack<Integer>temp=new Stack<>();

        while(st.size()>0){
            temp.push(st.pop());
        }
        st.push(72);

        while(temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println(st);
       // System.out.println(temp);
    }
}
