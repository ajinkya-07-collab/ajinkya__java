

import java.io.*;
class pr11{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Number of Rows : ");
		int rows=Integer.parseInt(br.readLine());
		int num=1;
		for(int i=1;i<=rows;i++){
			num=i;
			for(int j=rows;j>=i;j--){
				System.out.print(num++ +" ");
			}
			System.out.println();
		}
	}
}

			
