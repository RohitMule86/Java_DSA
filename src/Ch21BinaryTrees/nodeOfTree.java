package Ch21BinaryTrees;

class Node {
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}

public class nodeOfTree {

    //HW
    //Product of all elements of a tree
    //Product of non zero elements from a tree


    //Level/Height of a binary tree
    private static int levels(Node root){
        if (root == null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));
        //And maximum can be found by subtracting 1 from levels
    }

    //Size of a tree
    private static int size(Node root){
        if (root == null) return 0;
        return 1 + size(root.left) + size(root.right);
    }

    //Maximum node of a tree
    private static int max(Node root){
        if (root == null) return Integer.MIN_VALUE;
        int a = root.val, b = max(root.left), c = max(root.right);
        return Math.max(a, Math.max(b,c));
    }

    //Minimum node of a tree
    private static int min(Node root){
        if (root == null) return Integer.MIN_VALUE;
        int a = root.val, b = min(root.left), c = min(root.right);
        return Math.max(a, Math.max(b,c));
    }

    //Sum of all tree nodes
    private static int sum(Node root){
        if (root == null) return 0;
        return root.val + sum(root.left) + sum(root.right);
    }

    //Display tree nodes
    private static void display(Node root){
        if (root == null) return;
        System.out.print(root.val+" "); //self
        display(root.left); //left subtree
        display(root.right); //right subtree
    }

    public static void main(String[] args) {
        Node a = new Node(1); //a is the root
        Node b = new Node(41);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(6);
        Node f = new Node(5);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = f;

        Node g = new Node(10);
        Node h = new Node(20);
        c.left = g; e.right = h;

//        System.out.println(b.val);
//        System.out.println(a.left.val);

        display(a);
        System.out.println();
        System.out.println(sum(a));
        System.out.println(max(a));
        System.out.println(size(a));
        System.out.println(levels(a));
    }
}
