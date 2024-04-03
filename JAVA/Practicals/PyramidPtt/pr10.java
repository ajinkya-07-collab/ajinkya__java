

import java.util.*;
class pr10{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter ROWS:");
		int rows=sc.nextInt();
		int num=rows;

		for(int i=1;i<=rows;i++){
			for(int sp=i;sp<rows;sp++){
				System.out.print(" "+" ");
			}
			int ch=64+num;
			for(int j=1;j<=(2*i)-1;j++){
				if(j<i){
					System.out.print((char)ch+" ");
					ch++;
				}
				else{
					System.out.print((char)ch+" ");
					ch--;
				}
			
			}
			num--;

			System.out.println();
		}
	}
}

