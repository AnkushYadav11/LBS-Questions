
public class Q2 {

    public static int factorial(int num) {
        if (num <= 1) {
            return 1;
        }
        return num * factorial(num - 1);
    }

    public static void main(String[] args) {
        int num = 5;
        int fact = 1;
        for (int i = num; i > 0; i--) {
            fact *= i;
        }
        System.out.println("it is noraml factorial by iterator" + fact);
        System.out.println("it is factorial by recursion " + factorial(num));
    }
}
