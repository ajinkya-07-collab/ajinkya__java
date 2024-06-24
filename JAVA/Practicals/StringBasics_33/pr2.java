
import java.util.*;
class pr2{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st string:");
		String str1=sc.next();
		System.out.println("Enter 2nd string:");
		String str2=sc.next();
		str1=str1.concat(str2);
		System.out.println(str1);
		System.out.println(str1.length());
	}
}


