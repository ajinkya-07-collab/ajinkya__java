
import java.io.*;
class InputBr25{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Company Name : ");
		String cmpName=br.readLine();
		System.out.println("Enter Emlpoyee Name : ");
		String empName=br.readLine();
		System.out.println("Enter Employee ID : ");
		int empId=Integer.parseInt(br.readLine());
		System.out.println("Company Name : "+cmpName);
		System.out.println("Employee Name : "+empName);
		System.out.println("Employee ID : "+empId);
	}
}

