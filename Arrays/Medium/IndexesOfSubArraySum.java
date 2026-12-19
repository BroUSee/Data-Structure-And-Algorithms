class Solution {

  // This code is based on 1 based indexing and sol of GFG question not LC 
  static ArrayList<Integer> subarraySum(int[] arr, int tar) {
    int fir = 0, las = 0;
    int sum = 0;
    ArrayList<Integer> ans = new ArrayList<>();
    while (las < arr.length) {
      sum += arr[las];
      
      while (sum > tar && fir < las) {
        sum -= arr[fir++];
        continue;
      }
      
      if (sum == tar) {
        ans.add(fir + 1);
        ans.add(las + 1);
        return ans;
      }
      
      las++ ;
    }
    ans.add(-1);
    return ans ;
  }
}
