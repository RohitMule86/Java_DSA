package Ch18LinkedListPractice;

class node{
    int value;
    node next;
    node(int value){ //Constructor
        this.value = value;
    }
}

public class nodeClass {

    public static void print(node head){
        node temp = head;
        while(temp != null){
            System.out.print(temp.value+" ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        node a = new node(10);
        node b = new node(20);
        node c = new node(30);
        node d = new node(40);
        a.next = b;
        b.next = c;
        print(a);
    }
}
