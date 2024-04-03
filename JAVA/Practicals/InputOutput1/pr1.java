


import java.util.*;
class pr1{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num=sc.nextInt();
		if(num%2==0 && num!=0){
			System.out.println(num+" is EVEN Number");
		}
		else{
			System.out.println(num+" is ODD Number");
		}
	}
}

