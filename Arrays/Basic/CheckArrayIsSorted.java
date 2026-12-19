class Solution{
  public boolean checkArrayIsSorted(int[] arr){
      boolean isInc = true , isDec = true ;
      for (int i = 0; i < arr.length - 1; i++) {
          if(arr[i] > arr[i + 1]){
              isInc = false ;
              break ;
          }
      }
      for (int i = 0; i < arr.length - 1; i++) {
          if(arr[i] < arr[i + 1]){
              isDec = false ;
          }
      }
      return isDec || isInc;
  }
}
