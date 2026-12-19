class Solution {
  int maxSubarraySum(int[] arr) {
    int currSum = 0;
    int maxSum = Integer.MIN_VALUE;
    for (int i = 0; i < arr.length; i++) {
      if (currSum < 0)
        currSum = 0;
      currSum += arr[i];
      maxSum = Math.max(maxSum, currSum);
    }
    return maxSum;
  }
}
