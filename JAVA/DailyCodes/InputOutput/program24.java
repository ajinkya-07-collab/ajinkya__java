

import java.io.*;
class InputBr24{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Company Name : ");
		String cmpName=br.readLine();
		System.out.println("Enter Emlpoyee Name : ");
		String empName=br.readLine();
		System.out.println("Enter Employee ID : ");
		int empId=br.readLine();
		System.out.println("Company Name : "+cmpName);
		System.out.println("Employee Name : "+empName);
	}
}

