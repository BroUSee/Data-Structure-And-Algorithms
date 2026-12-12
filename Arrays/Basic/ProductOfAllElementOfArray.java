class ProductOfAllElementOfArray {

    public int productOfArray(int[] arr){
        int product = 1 ;
        for(int i:arr) product *= i; 
        return product ;
    }
}
