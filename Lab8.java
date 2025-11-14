import java.util.Scanner;
public class Lab8
{
	public static void main(String[] args)
	{	
	 Scanner sc = new Scanner(System.in);

	 System.out.println("Enter the month: ");
	 int month = sc.nextInt();
	 System.out.println("Enter the day: ");
	 int day = sc.nextInt();
	 System.out.println("Enter the year: ");
	 int year = sc.nextInt();

	 if (month * day == year)
	 System.out.println("The date is magic");
 	 else
	 System.out.println("The date is not magic");
	}
}