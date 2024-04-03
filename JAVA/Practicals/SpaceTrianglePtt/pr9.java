
import java.util.*;
class pr9{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter Rows :");
		int rows=sc.nextInt();

		for(int i=1;i<=rows;i++){

			for(int sp=1;sp<i;sp++){

				System.out.print(" "+" ");
			}
			int ch=64+rows;

			for(int j=i;j<=rows;j++){

				System.out.print((char)ch+" ");
				ch--;
				
			}
			
			System.out.println();
		}
	}
}

