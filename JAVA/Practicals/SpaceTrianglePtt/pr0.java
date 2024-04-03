
import java.util.*;
class pr0{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter Rows :");
		int rows=sc.nextInt();
		
		int num=rows;

		for(int i=1;i<=rows;i++){

			for(int sp=1;sp<=rows-i;sp++){

				System.out.print(" "+" ");
			}
        		int ch=64+num;

			for(int j=1;j<=i;j++){

         			System.out.print((char)ch+" ");
				ch++;
			}
			num--;
			System.out.println();
		}
	}
}

