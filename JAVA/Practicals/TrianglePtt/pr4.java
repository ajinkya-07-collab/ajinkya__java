
import java.io.*;
class pr4{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Rows : ");
		int rows=Integer.parseInt(br.readLine());
		char ch='A';
		for(int i=1;i<=rows;i++){
			char ch1=ch;
			for(int j=1;j<=i;j++){
				System.out.print(ch1++ +" ");
			
			}
			ch++;
			
			System.out.println();
		}
		
		
	}
}

