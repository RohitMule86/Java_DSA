package Ch18LinkedList;

class singlyLL{ //User defined data structure
    private Node head;
    private Node tail;
    private int size;

    void insertTail(int val){
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void insertHead(int val){
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void dispSLL(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    void sizeSLL(){
        System.out.println("The size of the SLL is "+size);
    }
}

public class testLinkedList {
    public static void main(String[] args) {
        singlyLL list = new singlyLL();
        list.insertTail(10);
        list.insertTail(20);
        list.insertTail(30);
        list.dispSLL();
        list.sizeSLL();
        list.insertHead(40);
        list.insertHead(50);
        list.dispSLL();
        list.sizeSLL();
    }
}
