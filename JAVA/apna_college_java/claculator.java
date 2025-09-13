


import java.util.*;

class Calculator{
	
	public static void main(String[] args){
	
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter 1st number :");
		int num1 = sc.nextInt();
		                                                                                                                                                            System.out.print("Enter 2nd number :");                                                                                                                     int num2 = sc.nextInt();
		
																					    System.out.println("Enter Opeartion to perform :");
		String operation = sc.next().toLowerCase();

		switch(operation){
			
			case "add":
				System.out.println("ADDITION = "+(num1 + num2));
				break;

			case "subtract":
				System.out.println("SUBSTRACTION = "+(num1 - num2));
				break;

			case "multiply":                                                                                                                                                           System.out.println("MULTIPLICATION = "+(num1*num2));                                                                                                        break;
			default:
				System.out.println("Invalid opeartion");
		}
	}
}
