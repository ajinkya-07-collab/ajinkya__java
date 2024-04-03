
import java.util.*;
class pr5{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter Rows :");
		int rows=sc.nextInt();

		for(int i=1;i<=rows;i++){

			int num=i;

			for(int sp=1;sp<=rows-i;sp++){

				System.out.print(" "+" ");
			}

			for(int j=1;j<=i;j++){

				System.out.print(num+" ");
				num+=i;
			}
			System.out.println();
		}
	}
}

