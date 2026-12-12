  public class SmallestNumberInArray {
      public static int largestInArray(int[] arr){
          int max = arr[0];
          for (int i : arr) {
              if(max > i) max = i ;
          }
          return max;
      }
  }
