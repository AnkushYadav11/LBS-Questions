public class Q9 {
    public static void main(String[] args) {
        int n = 5;
        int[] arr = {1,2,3,4,5,7,8};
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == n){
                System.out.println("The element "+n+" found at position "+i);
            }   
        }
    }
}
