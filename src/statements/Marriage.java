package statements;

import java.util.Scanner;

public class Marriage {

	public static void main(String[] args) {

		int age;
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        age = sc.nextInt();
      

        if (age >=18) {
            System.out.println("You are eligible for marriage.");
        } else {
            System.out.println("You are not yet eligible for marriage.");
        }

       
    }
	}

