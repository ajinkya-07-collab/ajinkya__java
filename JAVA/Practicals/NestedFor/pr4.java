


import java.util.*;
class pr4{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter rows : ");
		int rows=sc.nextInt();
		int num=0;
		for(int i=1;i<=rows;i++){
			for(int j=1;j<=rows;j++){
				System.out.print((char)(65+num)+" ");
				num+=2;
				
			}
			System.out.println();
		}
	}
}

