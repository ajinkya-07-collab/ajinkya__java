
import java.util.*;

class pr1{

	public static void main(String[]args){

		Scanner sc = new Scanner(System.in);

		int rows = sc.nextInt();

		int col = 0;

		for(int i=1;i<2*rows;i++){

			if(i<=rows){

				col = i;

			}

			else{
            
				col = 2*rows-i; //or col--
			}

			for(int j=1;j<=col;j++){

				System.out.print("#"+"\t");

			}
			System.out.println();

		}

	}

}
