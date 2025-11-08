package statements;

import java.util.Scanner;

public class pension {



	    public static void main(String[] args) {
	    	int age;

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Please enter your age: ");
	        age=sc.nextInt();


	        if (age >= 65) {
	            System.out.println("Congratulations! You are eligible for pension.");
	        } else {
	          
	            System.out.println("You are not yet eligible for pension.");
	        }

	       
	    }
	}
