import java.util.Scanner;

public class Amstrongrecur {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n;
        System.out.println("enter n: ");
        n = sc.nextInt();
        int temp = n;
        int Sum = amstrong(n, 0);
        if (temp == Sum) {
            System.out.println(n + "Number is Amstrong");
        } else {
            System.out.println(n + "Number is not Amstrong");
        }
    }

    public static int amstrong(int n, int sum) {
        if (n == 0) {
            return sum;
        }
        int digit = n % 10;
        int cube = digit * digit * digit;
        sum = sum + cube;

        return amstrong(n / 10, sum);

    }
}