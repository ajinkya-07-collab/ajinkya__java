
import java.util.*;

class pr7{

	public static void main(String[]args){

		Scanner sc = new Scanner(System.in);

		int rows = sc.nextInt();

		int col = 0;

		for(int i=1;i<2*rows;i++){

			if(i<=rows){

				col = rows - i;
			}

			else{

				col = i-rows;

			}

			int num = rows;

			for(int sp = 1;sp<=col;sp++){

				System.out.print("\t");
				num--;

			}

			if(i<=rows){

				col = i;

			}

			else{

				col=2*rows - i;

			}


			for(int j=1;j<=col;j++){

				System.out.print(num-- +"\t");

     			}

			System.out.println();

		}

	}

}
