package Stack;

import java.util.Stack;

public class InsertionInStack {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();

        st.push(12);
        st.push(23);
        st.push(43);
        st.push(54);

        Stack<Integer>temp=new Stack<>();
        System.out.println(st);
        int idx=2;
        int x=7;

        while(st.size()>idx){
            temp.push(st.pop());
        }
        System.out.println(st);

        temp.push(x);
        while(temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println(st);
    }
}
