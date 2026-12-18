class Solution {
    public void rotateArr(int arr[], int d) {
        d = d % arr.length ;
        reverseArr(arr , d  , arr.length - 1);
        reverseArr(arr , 0 , d - 1);
        reverseArr(arr , 0 , arr.length - 1);
    }
    
    public void reverseArr(int[] arr , int i , int j){
        while(i <= j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp ;
        
            i++ ;
            j-- ;
        }
    }
}
