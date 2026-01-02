public class Q1{
    public static void main(String[] args) {
        int decimal = 177;
        String octal = "";
        while(decimal != 0){
            int rem = decimal % 8;
            octal += rem;
            decimal /= 8;
        }
        char[] c = octal.toCharArray();
        int start = 0;
        for(int i=c.length-1;i>0;i--){
            if(start == i){
                break;
            }
            else{
                char temp = c[start];
                c[start] = c[i];
                c[i] = temp;
                start++;   
            }
        }
        System.out.print("Octal Number is:- ");
        for (char d : c) {
            System.out.print(d);
        }
    }
}