class Solution {
    static final ArrayList<Integer> alist = new ArrayList<>();
        static void printstack(Stack<Integer> st){
            if(st.isEmpty()) return;
            int num = st.pop();
            
            alist.add(num);
            printstack(st);

        }
    public static void reverseStack(Stack<Integer> st) {
       printstack(st);
       for(int a : alist){
           st.push(a);
       }
       alist.clear();
    }
}
