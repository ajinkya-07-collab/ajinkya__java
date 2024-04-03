
import java.io.*;
class Input28{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter your name : ");
		String name=br.readLine();
		br.close();
		System.out.print("Enter Society Name : ");
		String socName=br.readLine();
		System.out.print("Enter Wing : ");
		String wing=br.readLine();
		System.out.print("Enter flat no. : ");
		String flatno=br.readLine();
	}
}

