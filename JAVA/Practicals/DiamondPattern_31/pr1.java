

import java.util.*;
class pr1{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows");
		int rows=sc.nextInt();
		int col=0;
		int rows1=0;
		for(int i=1;i<=2*rows-1;i++){
			if(i<=rows){
				col=2*i-1;
				rows1=rows;

			}
			else{
				col=col-i;
				rows1=rows--;
			}
			for(int sp=i;sp<rows1;sp++){
				System.out.print("\t");
			}
			for(int j=1;j<=col;j++){
				System.out.print("*\t");
			
			}
			System.out.println();
		}
	}
}

