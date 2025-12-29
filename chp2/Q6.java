public class Q6 {
    public static void main(String[] args) {
        int i= 523223344;
        int x=3;
        int count = 0;
        while(i!=0){
            int rem = i%10;
            if(rem == x){
                count++;
            }
            i/=10;
        }
        System.out.println("Occurence:- "+count);
    }
}
