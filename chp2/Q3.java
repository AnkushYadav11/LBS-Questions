public class Q3 {
    public static void main(String[] args) {
        int num = 12;
        String binary ="";
        while(num !=0){
            int rem = num%2;
            binary +=rem;
            num/=2;
        }
        char[] n = binary.toCharArray();
    
        int start = 0;
        for(int i= n.length-1; i >= start;i--){
            if(start == i){
                break;
            }
            else{
                char temp = n[start];
                n[start] = n[i];
                n[i] = temp;
                start++;
            }
        }
        System.out.print("Decimal to Binary:- ");
        for (char c : n) {
            System.out.print(c);
        }
    }
}
