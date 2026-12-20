package Ch19Stack;

import java.util.Scanner;

public class stackUsingArraySwitch {

    public static class stack {
        private int[] outbuildStack = new int[5];
        private int idx = 0;

        boolean isEmpty() {
            return idx == 0;
        }

        boolean isFull() {
            return outbuildStack.length == idx;
        }

        void push(int x) {
            if (isFull()) {
                System.out.println("Stack is full.");
                return;
            }
            outbuildStack[idx] = x;
            idx++;
            System.out.println("Pushed value: "+x);
        }

        int pop() {
            if (isEmpty()) {
                System.out.println("Stack is empty.");
                return -1;
            }
            int top = outbuildStack[idx - 1];
            outbuildStack[idx - 1] = 0;
            idx--;
            return top;
        }

        int peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty.");
                return -1;
            }
            return outbuildStack[idx - 1];
        }

        void display() {
            for (int i = 0; i < idx; i++) {
                System.out.print(outbuildStack[i] + " ");
            }
            System.out.println();
        }

        int size() {
            return idx;
        }
    }

    public static void main(String[] args) {
        stack st = new stack();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\nChoose an operation:");
            System.out.print("1. Push ");
            System.out.print("2. Pop ");
            System.out.print("3. Peek ");
            System.out.print("4. Display ");
            System.out.print("5. Size ");
            System.out.print("6. IsEmpty ");
            System.out.print("7. IsFull ");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch(choice) {
                case 1 :
                    // Push operation
                    System.out.print("Enter the value to push: ");
                    int value = sc.nextInt();
                    st.push(value);
                    break;

                case 2 :
                    // Pop operation
                    int popped = st.pop();
                    if (popped != -1) {
                        System.out.println("Popped value: " + popped);
                    }
                    break;

                case 3 :
                    // Peek operation
                    int top = st.peek();
                    if (top != -1) {
                        System.out.println("Top of stack: " + top);
                    }
                    break;

                case 4 :
                    // Display operation
                    System.out.println("Stack contents:");
                    st.display();
                    break;

                case 5 :
                    // Size operation
                    System.out.println("Stack size: " + st.size());
                    break;

                case 6 :
                    // IsEmpty operation
                    System.out.println("Stack is empty: " + st.isEmpty());
                    break;

                case 7 :
                    // IsFull operation
                    System.out.println("Stack is full: " + st.isFull());
                    break;

                case 8 :
                    // Exit program
                    System.out.println("Exiting program.");
                    exit = true;
                    break;

                default :
                    // Invalid input
                    System.out.println("Invalid choice! Please choose a valid option.");
            }

        }
        sc.close();
    }
}
