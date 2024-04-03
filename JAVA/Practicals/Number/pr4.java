

import java.util.*;
class Fact4{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter NUM : ");
		int num=sc.nextInt();
		int temp=num;
		int fact=1;
		while(num>=1){
			fact=fact*num;
			num--;
		}
		System.out.println("Factorial of "+temp+" is "+fact);
	}
}

