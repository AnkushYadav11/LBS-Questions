class Q8{
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {1,2,3,4,5};
        for (int i = 0; i < arr1.length; i++) {
            if(arr1.length == arr2.length && arr1[i] == arr2[i]){
                System.out.println("Both arrays are equal");
            }else{
                System.out.println("Both arrays are not equals");
            }
        }
    }
}