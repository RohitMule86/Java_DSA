package Ch21BinaryTrees;

class treenode{
    int value;
    treenode l;
    treenode r;
    treenode(int value){
        this.value = value;
    }
}

public class binaryTreeTest {

    private static void display(treenode rt){
        if (rt == null) return;
        System.out.print(rt.value+" ");
        display(rt.l);
        display(rt.r);
    }

    public static void main(String[] args) {
        treenode a = new treenode(1);
        treenode b = new treenode(2);
        treenode c = new treenode(3);
        treenode d = new treenode(4);
        treenode e = new treenode(5);
        treenode f = new treenode(6);
        treenode g = new treenode(7);

        a.l = b; a.r = c;
        b.l = d; b.r = e;
        c.l = f; c.r = g;

        System.out.println(e.value);
        System.out.println(a.value);
        System.out.println(a.l.r.value);
        System.out.println(a.r.r.value);

        display(a);
    }
}
