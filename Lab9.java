import java.util.Scanner;

public class Lab9
{
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);

	  System.out.println("Enter the number of pennies: ");
	  int pennies = sc.nextInt();
	  System.out.println("Enter the number of nickels: ");
	  int nickels = sc.nextInt();
	  System.out.println("Enter the number of dimes: ");
	  int dimes = sc.nextInt();
	  System.out.println("Enter the number of quarters: ");
	  int quarters = sc.nextInt();
	
	  int totalCents = (pennies * 1) + (nickels * 5) + (dimes * 10) + (quarters * 25);
	   
	  if (totalCents == 100)
	  System.out.println("Congratulation, You have won.");
	  else if (totalCents > 100)
	  System.out.println("Sorry, the amount is greater than one dollar.");
	  else 
	  System.out.println("Sorry, the amount is less than one dollar.");
	
	}
}