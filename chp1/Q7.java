public class Q7 {
    public static void main(String[] args) {
        int num = 153;
        int sum = 0;
        while(num !=0){
            int rem = num %10;
            sum +=rem;
            num/=10;
        }
        System.out.println("Sum of digit of number:- "+sum);
    }
}
