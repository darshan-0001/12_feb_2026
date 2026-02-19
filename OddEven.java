import java.util.Scanner;

public class OddEven {
    Scanner sc = new Scanner(System.in);
   
   
     System.out.println("Enter the number you want to check : ");
      int x = sc.nextInt();
    if(x%2==0)
    {
        System.out.println("The given number is even..");
    }
    if(x%2>0)
    {
        System.out.println("The given number is odd..");
    }
    if(x<0)
    {
        System.out.println("The given number is negative number. Please enter the positive number.");
    }
    if(x==0)
    {
        System.out.println("The given number is zero. Please enter valid number.")
    }
}
