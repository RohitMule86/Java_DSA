package Ch21BinaryTrees;

public class traversal {

    //Preorder Display tree nodes
    private static void preorder(Node root){
        if (root == null) return;
        System.out.print(root.val+" "); //self
        preorder(root.left); //left subtree
        preorder(root.right); //right subtree
    }

    //Inorder Display tree nodes
    private static void inorder(Node root){
        if (root == null) return;
        inorder(root.left); //left subtree
        System.out.print(root.val+" "); //self
        inorder(root.right); //right subtree
    }

    //Postorder Display tree nodes
    private static void postorder(Node root){
        if (root == null) return;
        postorder(root.left); //left subtree
        postorder(root.right); //right subtree
        System.out.print(root.val+" "); //self
    }

    public static void main(String[] args) {
        Node a = new Node(1); //a is the root
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        System.out.print("Preorder: ");
        preorder(a);
        System.out.println();
        System.out.print("Inorder: ");
        inorder(a);
        System.out.println();
        System.out.print("Postorder: ");
        postorder(a);

    }
}
