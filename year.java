import java.util.Scanner;
public class year
{
	public static void main(String[] args) {
		System.out.print("Enter year = ");
		Scanner s = new Scanner(System.in);
		int yr = s.nextInt();
		if (yr%4==0 && yr%100!=0 || yr%400==0){
		    System.out.print("Yes..! " + yr + " is a leap year");
		}
		else{
		    System.out.print("Noo!..! " + yr + " is not a leap year");
		    
		   
		}
	}
}
