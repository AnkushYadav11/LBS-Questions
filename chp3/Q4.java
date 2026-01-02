public class Q4 {
    public static int fact(int num){
        if(num <=1){
            return 1;
        }
        return num * fact(num-1);
    }
    public static void main(String[] args) {
        int n = 145;
        int i = n;
        int strong =0;
        while(n !=0){
            int rem = n %10;
            strong += fact(rem);
            n/=10;
        }
        if(i == strong){
            System.out.println("Strong Number.");
        }else{
            System.out.println("Not a Strong Number.");
        }
    }
}
