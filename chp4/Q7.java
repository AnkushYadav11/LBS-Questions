class Q7{
    public static void main(String[] args) {
        int[] arr = {1,2,4,3,5};
        int max = arr[0];
        int secmax = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(max < arr[i]){
                max = arr[i];
            }
        }
        for (int j = 1; j < arr.length; j++) {
            if(max > arr[j] && secmax < arr[j]){
                secmax = arr[j];
            }
        }
        System.out.println(max);
        System.out.println(secmax);
    }
}