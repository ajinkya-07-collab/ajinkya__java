
import java.io.*;
class Input31{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter your name : ");
		String name=br.readLine();
		System.out.print("Enter Society Name : ");
		String socName=br.readLine();
		System.out.print("Enter Wing : ");
		char wing=br.readLine();
		System.out.print("Enter flat no. : ");
		int flatno=Integer.parseInt(br.readLine());
	}
}

