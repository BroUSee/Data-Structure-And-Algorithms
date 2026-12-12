class Solution{
    public int linearSearch(int[] arr , int tar){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == tar) return i;
        }
        return -1;
    }
}
