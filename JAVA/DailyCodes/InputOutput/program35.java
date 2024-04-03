
import java.io.*;
class Input35{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter your name : ");
		String name=br.readLine();
		System.out.print("Enter Society Name : ");
		String socName=br.readLine();
		System.out.print("Enter flat no. : ");
		int flatno=Integer.parseInt(br.readLine());
		System.out.print("Enter Wing : ");
		char wing=(char)br.read();
		//System.out.print("Enter flat no. : ");
		//int flatno=Integer.parseInt(br.readLine());
		System.out.println("Name : "+name);
		System.out.println("Society name : "+socName);
		System.out.println("Wing :"+wing);
		System.out.println("Flat no.: "+flatno);
	}
}

