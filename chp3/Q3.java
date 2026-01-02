public class Q3 {
    public static void main(String[] args) {
        int n = 6;
        int i = n*n;
        int num = 0;
        while(i!=0){
            int rem = i%10;
            num = rem;
            break;
        }
        if(n == num){
            System.out.println("Automorphic Number. "+num);
        }else{
            System.out.println("Not a Automorphic Number.");
        }
    }
}
