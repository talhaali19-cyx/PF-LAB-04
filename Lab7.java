import java.util.Scanner;
public class Lab7
{
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);

	  System.out.println("Enter the length of first rectangle: ");
	  int length1 = sc.nextInt();
	  System.out.println("Enter the width of first rectangle: ");
	  int width1 = sc.nextInt();
	  System.out.println("Enter the length of second rectangle: ");
	  int length2 = sc.nextInt();
	  System.out.println("Enter the width of second rectangle: ");
	  int width2 = sc.nextInt();

	  int area1 = length1 * width1;
	  int area2 = length2 * width2;

	  if (area1 > area2)
	  System.out.println("The rectangle first has greater area");
	  else if (area2 > area1)
	  System.out.println("The rectangle second has greater area");
	  else
	  System.out.println("The areas are same");
	}
}
