class Q1{
    public static void main(String[] args) {
        int num = 4;
        boolean isPrime = true;
        for(int i=2;i<num;i++){
            if(num % i == 0){
                isPrime = false;
            }
        }
        if(isPrime){
            System.out.println("It's a prime number.");
        }
        else{
            System.out.println("it's not a prime number.");
        }
    }
}