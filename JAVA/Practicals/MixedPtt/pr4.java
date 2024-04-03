
import java.io.*;
class pr4{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Rows: ");
		int rows=Integer.parseInt(br.readLine());
		int num=rows;
		for(int i=1;i<=rows;i++){
			int temp=num;
			for(int j=1;j<=i;j++){
				System.out.print(temp+" ");
				temp+=num;
			}
			num--;
			System.out.println();
		}
	}
}


