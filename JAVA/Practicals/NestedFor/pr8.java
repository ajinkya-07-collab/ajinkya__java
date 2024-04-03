
import java.util.*;
class pr8{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter rows : ");
		int rows=sc.nextInt();
		int num=1;
		for(int i=1;i<=rows;i++){
			for(int j=1;j<=rows;j++){
				System.out.print((char)(64+rows));
				System.out.print(num++ +" ");
			}
			System.out.println();
		}
	}
}
