package Ch25Heaps;

import java.util.PriorityQueue;

public class kThSmallestElement {
    public static void main(String[] args) {
        //To solve this problem we've
        //Method 1: Brute Force
        //Selection sort (k passes) then arr[k-1]
        //Method 2: Built-in sort (Quick sort/ Merge sort)
        //TC = O(n log n)
        //SC = O(log n)/O(n)
        //arr[k-1]
        //Method 3: Using heaps/priority queue
        //Two types of heaps are there. But, which heap?
        int[] arr = {10,2,8,3,-6,-2,9,-12};
        int k = 4;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int  ele: arr){
            pq.add(ele);
        }
        for (int i = 0; i < k-1; i++) {
            pq.remove();
        }
        System.out.println(pq.peek());
    }

}
