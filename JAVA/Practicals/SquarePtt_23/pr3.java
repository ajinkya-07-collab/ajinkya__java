

import java.util.*;

class pr3{

	public static void main(String[]args){

		Scanner sc = new Scanner(System.in);

		int rows = sc.nextInt();

		int num = rows;

		int ch = 96+num;

		for(int i=1;i<=rows;i++){

			for(int j=1;j<=rows;j++){

				if(i%2==1){

					if(j%2==1){

						System.out.print(((char)(96+num))+"\t");

					}

					else{
						System.out.print(num+"\t");

					}

				}

				else{
					if(j%2==1){

						System.out.print(num+"\t");

					}

					else{

						System.out.print(((char)(96+num))+"\t");

					}
				}
				num++;
			}
			System.out.println();
		}
	}
}

