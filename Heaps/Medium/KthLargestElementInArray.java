class Solution {

    // This Sol TC -> O(NlogN) and it runs in 44ms i want to know that why it is not running in 3 to 5 ms so this cmt is for knowing that 
    public int findKthLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int j = 0; j < arr.length; j++) {
            if (minHeap.size() >= k){
                if(minHeap.peek() < arr[j]){
                    minHeap.poll();
                    minHeap.add(arr[j]);
                }
                continue;
            }
            minHeap.add(arr[j]);
        }
        return minHeap.peek();
    }
}
