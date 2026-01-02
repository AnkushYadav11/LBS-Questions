class Q8{
    public static void main(String[] args) {
        int binary = 1100;
        int decimal=0;
        int count=0;
        int n =2;
        while(binary !=0) { 
            int rem = binary %10;
            if(count >=1){
                for(int i=0;i<count-1;i++){
                    n *= 2;
                }
                rem *= n;
                n =2;
            }
            decimal += rem;
            count++;
            binary /=10;
        }
        System.out.println("Decimal number:- "+decimal);
    }
}