import java.util.Scanner;

public class Lab1
{
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);

	  int x = 10;
	  int y = 15;
	  int z = 20;

	  if (!(x>10))
	  {
	     boolean cyx = (x <= 5 || y < 15);
	     boolean Cyx = ((x != 5) && (y != z));
	     boolean cYx = (x >= z || (x + y >= z));
	     boolean cyX = ((x <= y - z) && (y >= z) || (z - 2 != 20));
 
	   System.out.println("exp1: " + cyx); 
	   System.out.println("exp2: " + Cyx);
	   System.out.println("exp3: " + cYx); 
	   System.out.println("exp4: " + cyX);  
	 }
	}
}