package Ch18LinkedList;

public class shallowCopyOfANode {
    public static void main(String[] args) {
        Node a = new Node(10);
        Node temp = a; //Shallow copy
        System.out.println(a.val);
        System.out.println(temp.val);
        System.out.println(a);
        System.out.println(temp);
    }
}
