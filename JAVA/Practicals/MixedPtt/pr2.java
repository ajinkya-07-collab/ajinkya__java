

import java.io.*;
class pr2{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Rows: ");
		int rows=Integer.parseInt(br.readLine());
		int ch=64+rows;
		int num=rows;
		for(int i=1;i<=rows;i++){
			int temp=num;
		
			for(int j=1;j<=rows;j++){
				System.out.print((char)ch);
				System.out.print(temp+" ");
				temp--;
			}
			num++;
			System.out.println();
		}
	}
}


