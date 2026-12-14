class Solution {

  // TC -> O(NlogN)
  public int kthSmallest(int[] arr, int k) {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
    for (int j = 0; j < arr.length; j++) {
      if (maxHeap.size() >= k) {
        if (maxHeap.peek() > arr[j]) {
          maxHeap.poll();
          maxHeap.add(arr[j]);
        }
        continue;
      }
      maxHeap.add(arr[j]);
    }
    return maxHeap.peek();
  }
}
