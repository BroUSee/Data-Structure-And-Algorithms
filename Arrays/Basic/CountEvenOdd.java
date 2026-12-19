class Solution{
  
  // This method return even first 
  public int[] countEvenOrOdd(int[] arr){
      int even = 0 ;
      int odd = 0 ;
      for (int i = 0; i < arr.length; i++) {
          if((arr[i] & 1) == 0) even++ ;
          else odd++ ;
      }
      return new int[]{even,odd};
  }
}
