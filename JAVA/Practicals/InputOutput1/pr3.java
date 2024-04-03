


import java.util.*;
class pr3{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num=sc.nextInt();
		if(num%8==0){
			System.out.println(num+" is divisible by 8");
		}
		else{
			System.out.println(num+" is not divisible 8");
		}
	}
}

