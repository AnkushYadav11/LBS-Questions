public class Q6 {
    public static void main(String[] args) {
        int n1 = 12;
        int n2 = 18;
        int n3 = 0;
        int gcd = 0;
        if(n1 > n2){
            n3 =n2;
        }else{
            n3 = n1;
        }
        for(int i=2;i<n3;i++){
            if(n1 % i == 0 && n2 % i == 0){
                gcd = i;
            }
        }
        System.out.println("GCD Number");
        System.out.println("GCD:- "+ gcd);

        System.out.println("LCM Number");
        int lcm = (n1*n2)/gcd;
        System.out.println("LCM:- "+lcm);
        }
}