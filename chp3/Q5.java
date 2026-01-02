
public class Q5 {

    public static void main(String[] args) {
        int num = 6;
        int n = 0;
        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                n += i;
            }
        }
        if (num == n) {
            System.out.println("Perfect Number.");
        } else {
            System.out.println("Not a perfect Number.");
        }
    }
}
