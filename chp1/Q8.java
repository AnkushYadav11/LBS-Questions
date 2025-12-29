public class Q8 {
    public static void main(String[] args) {
        int num = 6;
        int sqrt = num*num;
        int n = 0;
        while(sqrt !=0){
            n = sqrt % 10;
            break;
        }
        if(num == n){
            System.out.println("Perfect Sqrt.");
        }else{
            System.out.println("Not a Perfect Sqrt.");
        }
    }
}
