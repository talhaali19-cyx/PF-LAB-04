import java.util.Scanner;
public class Lab4
{
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);


	  System.out.println("Enter first integers: ");
 	  int num1 = sc.nextInt();
 	  System.out.println("Enter second integers: ");
 	  int num2 = sc.nextInt();

	  if (num1 > num2)
	  System.out.println("The smaller value is " + num2);
	  if (num2 > num1)
	  System.out.println("The smaller value is " + num1);

	  if (num1 > 1)
	  System.out.println("num1 is positive: 1");
	  else if (num1 < 1)
	  System.out.println("num1 is negative: -1");
	  else
	  System.out.println("its equal to zero: 0");

	  System.out.println("Enter the third integer "); 
	  int num3 = sc.nextInt();

	  if (num1 > num2 && num2 > num3 )
	  System.out.println("The smaller value is " + num3);
	  if (num2 > num3 && num3 > num1)
	  System.out.println("The smaller value is " + num1);
	  if (num1 > num3 && num3 > num2)
	  System.out.println("The smaller value is " + num2);
	}
}
	 



