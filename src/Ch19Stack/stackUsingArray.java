package Ch19Stack;

public class stackUsingArray {

    public static class stack{
        private int[] arr = new int[5];
        private int idx = 0;

        boolean isEmpty(){
            if (idx == 0) return true;
            else return false;
        }

        boolean isFull(){
            if (arr.length == idx) return true;
            else return false;
        }

        void push(int x){
            if (isFull()){
                System.out.println("Stack is full.");
                return;
            }
            arr[idx] = x;
            idx++;
        }

        int pop(){
            if (isEmpty()){
                System.out.println("Stack is empty.");
                return -1;
            }
            int top = arr[idx-1];
            arr[idx-1] = 0;
            idx--;
            return top;
        }

        int peek(){
            if (idx==0){
                System.out.println("Stack is empty.");
                return -1;
            }
            return arr[idx-1];
        }

        void display(){
            for (int i=0; i<=idx-1; i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }

        int size(){
            return idx;
        }
    }

    public static void main(String[] args) {
        stack st = new stack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        System.out.println(st.peek());
        System.out.println(st.size());
        st.display();
        System.out.println(st.pop());
        st.display();
        System.out.println(st.size());
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
        st.push(50);
        st.push(60);
        System.out.println(st.isFull());
        st.push(222);
    }
}
