class Solution {

    // This is brute force approach of this question and TC -> O(N^2)
    public int[] twoSum(int[] arr, int target) {
        int[] ans = new int[2];
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = i + 1 ; j < arr.length ; j++){
                if(arr[i] + arr[j] == target){
                    ans[0] = i ;
                    ans[1] = j ;
                    return ans ;
                }
            }
        }
        return ans ;
    }

    // This is an optimised approach which takes O(N) times so TC -> O(N) & SC -> O(N)
    public int[] twoSum(int[] arr, int target) {
          HashMap<Integer , Integer> hs = new HashMap<>();
          int[] ans = new int[0];
          for(int i = 0 ; i < arr.length ; i++){
              int remaining = target - arr[i] ;
              if(hs.getOrDefault(remaining , -1) != -1){
                  return new int[] {hs.get(remaining) , i};
              }
              hs.put(arr[i] , i);
          }
          return ans ;
      }
}
