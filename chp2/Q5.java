class Q5{
    public static void main(String[] args) {
        int i = 8050210;
        System.out.println("Before :- "+i);
        int rev=0;
        int num =0;
        while(i!=0){
            int rem = i%10;
            if(rem == 0){
                rem =1;
            }
            rev = (rev*10)+rem;
            i/=10;
        }
        while(rev!=0){
            int rem = rev %10;
            num = (num*10)+rem;
            rev/=10;
        }
        System.out.println("Replaced Number:-"+num);
    }
}