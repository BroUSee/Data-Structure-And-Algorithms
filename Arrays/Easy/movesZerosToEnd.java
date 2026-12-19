class Solution {
  void pushZerosToEnd(int[] arr) {
    int fir = 0, las = 0;
    while (las < arr.length) {
      if (arr[fir] != 0) {
        fir++;
      } else if (arr[fir] == 0 && arr[las] != 0) {
        int temp = arr[fir];
        arr[fir] = arr[las];
        arr[las] = temp;
        fir++;
      }
      las++;
    }
  }
}
