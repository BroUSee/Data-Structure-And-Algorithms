class ReverseArray {


  // It reverse all array
  public static void reverseArray(int[] arr){
        int fir = 0 ; int las = arr.length - 1 ;
        while(fir < las) {
            int temp = arr[fir];
            arr[fir] = arr[las];
            arr[las] = temp ;
            fir++ ;
            las-- ;
        } 
    }

  // It reverse a part of array
    public static void reverseArray(int[] arr , int fir , int las){
        while(fir < las) {
            int temp = arr[fir];
            arr[fir] = arr[las];
            arr[las] = temp ;
            fir++ ;
            las-- ;
        } 
    }
}
