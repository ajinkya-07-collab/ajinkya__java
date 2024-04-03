



import java.util.*;
class pr5{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number: ");
		int num=sc.nextInt();
		if(num%16==0){
			System.out.println(num+" is presnt in table of 16");
		}
		else{
			System.out.println(num+" is not present in table of 16");
		}
	}
}

