package Ch18LinkedListPractice;

class singlyLinkedList{
    node head;
    node tail;
    int size;

    //Insert at tail
    void insertTail(int value){
        node temp = new node(value);
        if (head == null) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    //Insert at head
    void insertHead(int value){
        node temp = new node(value);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }

    //Insert at particular index
    void insertIdx(int idx, int value){
        //Case 1:
        if (idx == 0){
            insertHead(value);
            return;
        }
        //Case 2:
        if (idx == size) {
            insertTail(value);
            return;
        }
        //Case 3:
        if (idx < 0 || idx > size){
            System.out.println("Invalid index.");
            return;
        }
        node temp = new node(value);
        node x = head;
        for(int i=1; i<=idx-1; i++){
            x = x.next;
        }
        //Insert
        temp.next = x.next;
        x.next = temp;
        size++;
    }

    //Delete at tail
    void deleteTail(){

    }

    //Delete at head
    void deleteHead(){
        if (head == null) throw new Error("List is Empty.");
        head = head.next;
        size--;
    }

    //Delete at a particular index
    void deleteIdx(int idx){
        if (idx == 0){
            deleteHead();
            return;
        }
        if (head == null) throw new Error("List is empty.");
        if (idx<0 || idx>=size) throw new Error("Invalid Index.");
        node temp = head;
        for(int i=1; i<=idx-1; i++){
            temp = temp.next;
        }
        //Maintain tail after deletion
        if (temp.next == tail) tail = temp;
        temp.next = temp.next.next;
        size--;
    }

    //Display method
    void display(){
        node temp = head;
        while (temp != null){
            System.out.print(temp.value+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    //Middle of the linked list leetcode 876
    void middle(){
        node temp = head;
        int middle = size/2;
        System.out.println(middle);
//        for(int i=0; i<size; i++){
//            System.out.print(temp.value+" ");
//            temp = temp.next;
//        }
        for (int i=0; i<size; i++){
            while (middle != i){
                temp = temp.next;
            }
        }
    }

}

public class implementationOfSLL {
    public static void main(String[] args) {
        singlyLinkedList listA = new singlyLinkedList();
        listA.insertTail(10);
        listA.insertTail(20);
        listA.insertTail(30);
        listA.insertTail(40);
        listA.insertTail(50);
        listA.display();
    }
}
