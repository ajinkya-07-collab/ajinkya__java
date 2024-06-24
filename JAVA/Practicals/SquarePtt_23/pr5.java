
import java.util.*;

class pr5{

	public static void main(String[]args){

		Scanner sc = new Scanner(System.in);

		int rows = sc.nextInt();

		int num = rows;

		for(int i=1;i<=rows;i++){

			for(int j=1;j<=rows;j++){

				if(i%2==1){

					if(j%2==1){

						System.out.print(num++ +"\t");

					}
					else{

						System.out.print("$"+"\t");

					}

				}
				else{

					System.out.print(num+"\t");

				}

			}
			if(i%2==0){

				num--;

			}
		
			System.out.println();

		}

	}

}
