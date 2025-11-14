import java.util.Scanner;
public class Lab10
{
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);
	
	  System.out.println("Number of books purchased: ");
	  int books = sc.nextInt();

	  if (books == 0)
	  System.out.println("You earned 0 points.");
	  else if (books == 1)
	  System.out.println("You earned 5 points.");
	  else if (books == 2)
	  System.out.println("You earned 15 points.");
	  else if (books == 3)
	  System.out.println("You earned 30 points.");
	  else
	  System.out.println("You earned 60 points.");
	
	}
}