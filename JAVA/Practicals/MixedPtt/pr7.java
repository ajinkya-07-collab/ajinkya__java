
import java.io.*;
class pr7{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Rows: ");
		int rows=Integer.parseInt(br.readLine());
		//int temp=rows
		int num=2;
		for(int i=1;i<=rows;i++){
			for(int j=rows;j>=i;j--){
				System.out.print(num+" ");
				num+=2;;
			
			}
		
			System.out.println();
		}
	}
}

