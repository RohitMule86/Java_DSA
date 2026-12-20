package Ch20Queue;

import java.util.LinkedList;
import java.util.Queue;

public class testQueue {
    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        //Add operations
        int front = 0;
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        System.out.println(que);
        for (int i = 0; i < 4; i++) {
            System.out.println(que);
        }
    }
}
