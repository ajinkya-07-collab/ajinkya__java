
import java.util.*;
class pr10{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter Rows :");
		int rows=sc.nextInt();


		for(int i=1;i<=rows;i++){

			for(int sp=1;sp<i;sp++){

				System.out.print(" "+" ");
			}
         		int ch=64+i;

			for(int j=i;j<=rows;j++){

				if(rows%2==1){

					if(j%2==1){

						System.out.print((char)ch+" ");

					}
					else{
						System.out.print(ch+" ");

					}
					ch++;
				}
				else{

					if(j%2==1){

						System.out.print(ch+" ");

					}
					else{
						System.out.print((char)ch+" ");

					}
					ch++;
				}
				

			}
			
			System.out.println();
		}
	}
}

