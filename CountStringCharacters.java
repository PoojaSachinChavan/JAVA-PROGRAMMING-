import java.util.Scanner;

public class CountStringCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();
        int count = 0;
        String str1 = str.toUpperCase();
        System.out.println("The string in uppercase is: " + str1);

    }
}