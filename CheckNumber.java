import java.util.Scanner;

public class CheckNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the you want to check : ");
        int x = sc.nextInt();
        if(x==0)
        {
            System.out.println("The given number is zero..");
        }
        if(x>0)
        {
            System.out.println("The given number is +ve number..");
        }
        if(x<0)
        {
            System.out.println("The given number is -ve number..");
        }
    }
}
