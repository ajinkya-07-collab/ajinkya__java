
import java.util.*;
class Palindrome6{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter NUM : ");
		int num=sc.nextInt();
		int rev=0;
		int temp=num;
		while(num>0){
			int rem=num%10;
			rev=rev*10+rem;
			num/=10;
		}
		if(rev==temp){
			System.out.println(temp+" is PALINDROME NO.");
		}
		else{
			System.out.println(temp+" is NOT A PALINDROME NO.");
		}
	}
}

