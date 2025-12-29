public class Q1 {
    public static void main(String[] args) {
        int n1 = 12;
        int n2 = 18;
        int n3 =(n1>n2)? n2:n1;
        int gcd =0;
        int lcm =0;
        for(int i=2;i<n3;i++){
            if(n1 % i ==0 && n2 % i==0){
                gcd = i;
            }
        }
        lcm = (n1*n2)/gcd;
        System.out.println("LCM:- "+ lcm);
    }
}
