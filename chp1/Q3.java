public class Q3 {
    public static void main(String[] args) {
        int num = 151;
        int n = num;
        int rev = 0;
        while(num !=0){
            int rem = num %10;
            rev = (rev*10)+rem;
            num /=10;
        }
        System.out.println("Pelindrom:- "+rev);
        if(n == rev){
            System.out.println("Number is Pelindrom.");
        }else{
            System.out.println("Number is not Pelindrom.");
        }
    }
}
