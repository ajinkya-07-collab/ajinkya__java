

import java.io.*;
class Factors1{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter num: ");
		int num=Integer.parseInt(br.readLine());
		System.out.print("Factors of "+num+" are : ");
		int temp=1;
		while(temp<=num){
			if(num%temp==0){
				System.out.print(temp+",");
			}
			temp++;
		}
		System.out.println();
	}
}

				
