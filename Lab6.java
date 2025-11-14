import java.util.Scanner;

public class Lab6
{
	public static void main(String[] args)
	{
	  Scanner sc = new Scanner(System.in);

	  System.out.print("Enter a number between 1 and 10: ");
	  int number = sc.nextInt();

	  String romanNumeral;
	  switch(number)
	 {
	  case 1:  romanNumeral = "I"; break;
	  case 2:  romanNumeral = "II"; break;
  	  case 3:  romanNumeral = "III"; break;
          case 4:  romanNumeral = "IV"; break;
          case 5:  romanNumeral = "V"; break;
          case 6:  romanNumeral = "VI"; break;
          case 7:  romanNumeral = "VII"; break;
          case 8:  romanNumeral = "VIII"; break;
          case 9:  romanNumeral = "IX"; break;
          case 10: romanNumeral = "X"; break;
          default:
                romanNumeral = null;
	  }

	 if (romanNumeral != null) 
            System.out.println("The Roman numeral for " + number + " is " + romanNumeral + ".");
         else 
            System.out.println("Error: Number must be between 1 and 10.");

         sc.close();
	}  
}