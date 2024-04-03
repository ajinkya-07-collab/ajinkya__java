
import java.util.*;
class Input37{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your name : ");
		String name=sc.next();
		System.out.print("Enter Society Name : ");
		String socName=sc.next();
		System.out.print("Enter Wing : ");
		char wing=sc.next().charAt(0);
		System.out.print("Enter flat no. : ");
		int flatno=sc.nextInt();
		System.out.println("Name : "+name);
		System.out.println("Society name : "+socName);
		System.out.println("Wing :"+wing);
		System.out.println("Flat no.: "+flatno);
	}
}

