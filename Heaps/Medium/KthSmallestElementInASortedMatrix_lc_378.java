class Solution {

    // This sol takes 14ms on Lc and remeber to optimise to take 0 ms or 1 to 2 ms on lc.
    public int kthSmallest(int[][] arr, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b - a);

        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j < arr.length ; j++){
                if(maxHeap.size() >= k){
                    if(maxHeap.peek() > arr[i][j]){
                        maxHeap.poll();
                        maxHeap.add(arr[i][j]);
                    }
                    continue ;
                }
                maxHeap.add(arr[i][j]);
            }
        }
        return maxHeap.peek();
    }
}
