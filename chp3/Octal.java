public class Octal {
    public static void main(String[] args) {
        int octal = 261;
        int count=0;
        int n = 8;
        int decimal = 0;
        while (octal !=  0) { 
            int rem = octal % 10;
            if(count>=1){
                for (int i = 0; i < count-1; i++) {
                    n *=8;
                }
                rem *=n;
                n =8;
            }
            decimal += rem;
            count++;
            octal /=10;
        }
        System.out.println("Octal to decimal:- " + decimal);
    }
}