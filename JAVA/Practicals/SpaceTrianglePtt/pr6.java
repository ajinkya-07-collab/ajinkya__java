
import java.util.*;
class pr6{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter Rows :");
		int rows=sc.nextInt();

		int num=rows;

		for(int i=1;i<=rows;i++){

			for(int sp=1;sp<i;sp++){

				System.out.print(" "+" ");
			}

			for(int j=i;j<=rows;j++){

				System.out.print(num+" ");
				
			}
			num--;
			
			System.out.println();
		}
	}
}

