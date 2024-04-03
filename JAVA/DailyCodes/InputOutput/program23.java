

import java.io.*;
class InputBr23{
	public static void main(String[]args)throws IOException{

		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		System.out.print("Enter Company Name :");
		String cmpName=br.readLine();
		System.out.print("Enter Employee Nmae : ");
		String empName=br.readLine();
		System.out.println("Company Name : "+cmpName);
		System.out.println("Employee Name : "+empName);

	}
}

