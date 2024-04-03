
import java.util.*;
class Rev5{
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
		System.out.println("Reverse of "+temp+" is "+rev);
	}
}

