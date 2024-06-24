

import java.util.*;

class pr1{

	public static void main(String[]args){
		
		Scanner sc = new Scanner(System.in);

		int rows = sc.nextInt();

		int ch1 = 64+rows;

		int ch2 = 96+rows;

		for(int i=1;i<=rows;i++){

			for(int j=1;j<=rows;j++){

				if(j==1){

					System.out.print((char)ch1+"\t");

				}

				else{

					System.out.print((char)ch2+"\t");

				}

				ch1++;
				ch2++;

			}

			System.out.println();

		}

	}

}

