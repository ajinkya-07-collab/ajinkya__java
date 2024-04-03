
import java.util.*;
class Scanner11{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter name : ");
		String name=sc.next();
		System.out.print("Enter coolege name : ");
		String clgName=sc.next();
		System.out.print("Enter student id : ");
		int id=sc.nextInt();
		System.out.print("Enter CGPA : ");
		float cgpa=sc.nextFloat();
		System.out.println("Student name : "+name);
		System.out.println("College name : "+clgName);
		System.out.println("ID : "+id);
		System.out.println("CGPA : "+cgpa);
	}
}

