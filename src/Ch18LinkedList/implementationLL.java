package Ch18LinkedList;

class SLL{ //User defined data structure
    private Node head;
    public Node tail;
    private int size;

    //Insert at tail
    void insertAtTail(int val){
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    //Insert at head
    void insertAtHead(int val){
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }

    //Insert at a particular index
    void insertAtIdx(int idx, int val){
        //Case 1
        if (idx == 0){
            insertAtHead(val);
            return;
        }
        //Case 2
        if (idx == size){
            insertAtTail(val);
            return;
        }
        //Case 3
        if (idx > size || idx < 0){
            System.out.println("Invalid Index!");
            return;
        }
        Node temp = new Node(val);
        Node x = head;
        for (int i = 1; i <= idx-1; i++){
            x = x.next;
        }
        //Insertion
        temp.next = x.next;
        x.next = temp;
        size++;
    }

    //Delete at tail
    void deleteAtTail(){
        if (head == null) throw new Error("List is empty.");

    }

    //Delete at head
    void deleteAtHead(){
        if (head == null) throw new Error("List is empty.");
        head = head.next;
        size--;
    }

    //Delete at particular index
    void deleteAtIdx(int idx){
        if (idx==0){
            deleteAtHead();
            return;
        }
        if (head == null) throw new Error("List is empty.");
        if (idx<0 || idx>=size) throw new Error("Invalid Index.");
        Node temp = head;
        for (int i = 1; i <= idx-1; i++) {
            temp = temp.next;
        }
        //Maintain tail after deletion
        if (temp.next == tail) tail = temp;
        temp.next = temp.next.next;
        size--;
    }

    //Get
    int get(int idx) throws Error{ //Throws error if invalid syntax instead returning -1
        if (idx == size-1) return tail.val;
        if (idx >= size || idx < 0) {
            throw new Error("Bhai, error");
        }
        Node temp = head;
        for (int i = 1; i <= idx; i++) {
            temp = temp.next;
        }
        return temp.val;
    }

    //Set
    void set(int idx, int val) throws Error{ //Throws error if invalid syntax instead returning -1
        if (idx == size-1){
            tail.val = val;
            return;
        }
        if (idx >= size || idx < 0) {
            throw new Error("Bhai, error"); //Self created error.
        }
        Node temp = head;
        for (int i = 1; i <= idx; i++) {
            temp = temp.next;
        }
        temp.val = val;
    }

    //Display linked list
    void display(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    //Size
    void size(){
        System.out.println("The length of linked list is "+size);
    }
}

public class implementationLL {
    public static void main(String[] args) {
        SLL list = new SLL();
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.display();
        list.insertAtTail(40);
        list.display();
        list.insertAtHead(50);
        list.display();
        list.insertAtIdx(4,80);
        list.display();
        list.insertAtIdx(10,23);
        list.display();
        System.out.println(list.get(3));
        //System.out.println(list.get(-1)); //Throws an error (Self created!)
        list.display();
        list.set(2,90);
        list.display();
        list.size();
        list.deleteAtHead();
        list.size();
        list.display();
        list.size();
        list.deleteAtIdx(2);
        list.display();
        list.size();
        System.out.println(list.tail.val);
    }
}
