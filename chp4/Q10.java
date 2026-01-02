public class Q10 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int start =0;
        for(int i=arr.length-1;i>0;i--){
            if(start == i ){
                break;
            }
            else{
                int temp = arr[start];
                arr[start] = arr[i];
                arr[i] = temp;
                start++;
            }
        }
        for (int i : arr) {
            System.out.print(i+ " ");
        }
    }
}
