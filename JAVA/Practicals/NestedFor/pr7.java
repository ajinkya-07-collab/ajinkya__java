
import java.util.*;
class pr7{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter rows : ");
		int rows=sc.nextInt();
		for(int i=1;i<=rows;i++){
			for(int j=rows;j>=1;j--){
				
				System.out.print((char)(96+j)+" ");
			
			}
			System.out.println();
		}
	}
}
