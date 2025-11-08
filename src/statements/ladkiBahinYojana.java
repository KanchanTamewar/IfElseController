package statements;
import java.util.Scanner;
public class ladkiBahinYojana {

	public static void main(String[] args) {
	
		String gender;
		int age;
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter Gender:");
		gender=sc.next();
		
		System.out.println("Please Enter Age:");
		age=sc.nextInt();
		
		if(age>=21 && gender.equalsIgnoreCase("Female"))
		{
			System.out.println("You are Eligible for Yojna");
		}
		else {
			System.out.println("You are not Eligible for Yojna");
		}

	}

}
