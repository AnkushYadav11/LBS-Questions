public class Q2 {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {6,7,8,9,0};
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < arr1.length; i++) {
                sum1 += arr1[i];
        }
        for (int j = 0; j < arr2.length; j++) {
                sum2 += arr2[j];
        }
        System.out.println("max variable's of arrays are:- "+ sum1 + " and "+sum2);
        System.out.println(sum1+sum2);
    }
}
