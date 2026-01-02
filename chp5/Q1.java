
import java.util.*;

class Q1 {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5,12};
        int[] arr2 = {6, 7, 8, 9, 10,11};
        int n = arr1.length + arr2.length;
        int[] arr3 = new int[n];

        for (int i = 0; i < arr1.length; i++) {
            arr3[i] = arr1[i];
        }

        for (int j = 0; j < arr2.length; j++) {
            arr3[arr1.length + j] = arr2[j];
        }

        for (int i = 0; i < arr3.length; i++) {
            for (int j = i+1; j < arr3.length; j++) {
                if(arr3[i] > arr3[j]){
                    int temp = arr3[i];
                    arr3[i] = arr3[j];
                    arr3[j] = temp;
                }
            }   
        }

        System.out.println(Arrays.toString(arr3));

        int arr = arr3.length / 2;
        if(arr %2 ==0){
            float a = arr3[arr] + arr3[arr-1];
            float b = a/2;
            System.out.println(b);
        }
        else{
            System.out.println(arr3[arr]);
        }
    }
}
