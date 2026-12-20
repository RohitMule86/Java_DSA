package Ch19Stack;

public class linkedListImpleOfStack {

    public static class nd{
        int val;
        nd nxt;
        nd(int val){
            this.val = val;
            this.nxt = null;
        }
    }

    public static class stk{
        nd head = null;
        int size = 0;
        void push(int x){
            nd tmp = new nd(x);
            tmp.nxt = head;
            head = tmp;
            size++;
        }

        int size(){
            return size;
        }

        int pop(){
            if (head == null) {
                System.out.println("The stack is empty.");
                return -1;
            }
            int x = head.val;
            head = head.nxt;
            size--;
            return x;
        }

        int peek(){
            if (head == null){
                System.out.println("The stack is empty.");
                return -1;
            }
            int x = head.val;
            return x;
        }

        boolean isEmpty(){
            if (head == null) return true;
            //OR
            //if(size==0) return true;
            else return false;
        }

        //isFull() cannot be implemented because ll has not the fixed size.

        void display(nd head){
            //By using recursion
            //If iterative method is used the method will print it in reverse order.
            display(head);
        }

        void displayRec(nd h){
            if (h==null) return;
            displayRec(h.nxt);
            System.out.print(h.val+" ");
        }

    }

    public static void main(String[] args) {
        stk stc = new stk();
        stc.push(10);
        stc.push(20);
        stc.push(30);
        stc.push(40);
        System.out.println(stc.peek());
        System.out.println(stc.size);
        System.out.println(stc.pop());
        System.out.println(stc.size);
        System.out.println(stc.isEmpty());
    }
}
