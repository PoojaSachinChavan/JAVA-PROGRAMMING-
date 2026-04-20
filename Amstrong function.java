import java.util.Scanner;
public class Amst{
    public static Scanner sc=new Scanner(System.in);
    public static void main(String[]args){
        int n;
        System.out.println("enter n: ");
        n=sc.nextInt();
        int temp=n;
        int sum=amstrong(n);
        if(sum==temp){
            System.out.println("Amstrong ");

        }
        else{
            System.out.println("not amstrong ");
        }


    }
    public static int amstrong(int n){
        int digit,sum=0;
        
        while(n!=0){
            digit=n%10;
            sum=sum+(digit*digit*digit);
            n=n/10;
        }
        System.out.println(sum);
        return sum;

    } 
}