
public class Q7 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        int d = 8;

        for (int x = 0; x < d; x++) {
            int a = arr[0];
            for (int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = a;
            
            System.out.println();
            for (int i : arr) {
                System.out.print(i+" ");
            }
        }
    }
}
