public class Q4 {
    public static int sum(int num){
        if(num <=1){
            return  1;
        }
        return  num * sum(num-1);
    }
    public static void main(String[] args) {
        int num = 145;
        int rev =0;
        while (num!=0) { 
            int rem = num%10;
            rev += sum(rem);
            num/=10; 
        }
        System.out.println("Sum of number using recursion:- "+ rev);
    }
}
