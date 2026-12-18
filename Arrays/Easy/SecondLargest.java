class Solution {
    public int getSecondLargest(int[] arr) {
        int max = Integer.MIN_VALUE ;
        int secondMax = -1 ;
        for(int i = 0 ; i < arr.length ; i++){
            if(max < arr[i]){
                secondMax = max != Integer.MIN_VALUE ? max : -1;
                max = arr[i];
            }else if(secondMax < arr[i] && max > arr[i]){
                secondMax = arr[i];
            }
        }
        return secondMax ;
    }
}
