package Stack;

import java.util.Stack;

public class DisplayStackRecursively {

    public static void displayRecursively(Stack<Integer>st){
        if(st.size()==0){
            return;
        }
        int top=st.pop();
        displayRecursively(st);
        System.out.print(top+" ");
        st.push(top);
    }
    public static void insertAtBottom(Stack<Integer>st){
      if(st.isEmpty()){   //st.size()==0
          st.push(32);
          return;
      }
      int top=st.pop();
      insertAtBottom(st);
      st.push(top);
    }


    public static void main(String[] args) {

        Stack<Integer>st=new Stack<>();
        st.push(12);st.push(54);
        st.push(85);st.push(65);


        //display using recursion
        //displayRecursively(st);
        insertAtBottom(st);
        //System.out.println(st);
        displayRecursively(st);

        //display using stack
//        Stack<Integer>temp=new Stack<>();
//
//
//        while (st.size()>0){
//            temp.push(st.pop());
//        }
//
//        while (temp.size()>0){
//            System.out.print("[ "+temp.peek()+" ]");
//            st.push(temp.pop());
//        }
    }
}
