import java.util.Scanner;

public class Lab2
{
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);

	  int x = 3;	
	  int y = 4;
	  int z = 7;
	  int w = 1;

	  boolean exp1 = (x == y );
	  boolean exp2 = (x != z );
	  boolean exp3 = (y == z - 3);
	  boolean exp4 = (!(z > w));
	  boolean exp5 = (x + y < z);

	  System.out.println("x == y: " + (x == y ));
	  System.out.println("x != z: " + (x != z ));
	  System.out.println("y == z – 3: " + (y == z - 3) );
	  System.out.println("!(z > w): " + ! (z > w));
	  System.out.println("x + y < z: " + (x + y < z));
	}
}
	  
	  
	  
	  