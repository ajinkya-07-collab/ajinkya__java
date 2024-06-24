

import java.util.*;

class pr2{

	public static void main(String[]args){

		Scanner sc = new Scanner(System.in);

		int rows = sc.nextInt();

		int ch1 = 64+rows;

		int ch2 = 96+rows;

		for(int i=1;i<=rows;i++){

			for(int sm=i;sm<rows;sm++){

				System.out.print((char)ch2+"\t");
			ch1++;
			ch2++;

			}

			for(int bg=1;bg<=i;bg++){

				System.out.print((char)ch1+"\t");
			ch1++;
			ch2++;

			}
			
			System.out.println();

		}

	}
}
