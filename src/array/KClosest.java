package array;

import java.util.PriorityQueue;

class KClosest {
    public int[][] kClosest(int[][] points, int K) {
        
        // we already add the biggest distance ordenated in the top of the queue
        // the biggest in the top so we can remove it when the size is bigger than 
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (p1, p2) -> 
                (p2[0] * p2[0] + p2[1] * p2[1]) 
              - (p1[0] * p1[0] + p1[1] * p1[1])
        );


        // then if the size is bigger than K we remove the biggest distance because we want the K smallest(closest) distances
        for (int[] p : points) {
            pq.offer(p);
            if (pq.size() > K) {
                pq.poll();
            }
        }
        

        // then we build the result array
        int[][] res = new int[K][2];
        for (int i = K - 1; i >= 0; i--) {
            res[i] = pq.poll();
        }

        return res;
    }
}

