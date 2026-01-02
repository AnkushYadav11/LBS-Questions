class Q1{
    public static boolean prime(int num){
        for (int i = 2; i < num; i++) {
            if(num % i ==0 ){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int sum =0;
        for(int i=0;i<10;i++){
            if(prime(i)){
                sum += i;
            }
        }
        System.out.println("Sum is:- "+sum);
    }
}