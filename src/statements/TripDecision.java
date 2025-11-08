package statements;
import java.util.Scanner;

public class TripDecision {

	public static void main(String[] args) {
		int bud;
		System.out.println("Please Enter budget value:");
		Scanner sc=new Scanner(System.in);
		bud=sc.nextInt();
		
		if(bud>=1000)
		{
			System.out.println("Trip to Chandigarh");
		}
		else {
			System.out.println("Trip to Goa");
		}
		// TODO Auto-generated method stub

		int age;
		System.out.println("Please Enter your age:");
		//Scanner sc=new Scanner(System.in);
		 age=sc.nextInt();
		
		if(age>=18)
		{
			System.out.println("Eligible for voting");
		}
		else {
			System.out.println("Not Eligible for voting");
		}
	}

}
