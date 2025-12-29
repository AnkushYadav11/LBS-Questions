
public class Q4 {
    
    public static void main(String[] args) {
        int num = 153;
        int n = num;
        int arm = 0;
        while (num != 0) {
            int rem = num % 10;
            arm += (rem * rem * rem);
            num /= 10;
        }
        System.out.println("Arm number:- " + arm);

        if (n == arm) {
            System.out.println("ArmStrong Number.");
        } else {
            System.out.println("Not.");
        }
    }
}
