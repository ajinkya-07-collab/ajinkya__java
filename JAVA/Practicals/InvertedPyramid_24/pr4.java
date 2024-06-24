
import java.util.*;
class pr4{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows : ");
		int rows=sc.nextInt();
		int temp=rows;
		for(int i=1;i<=rows;i++){
			for(int sp=1;sp<i;sp++){
				System.out.print(" "+" ");
			}
			int num=1;
			for(int j=1;j<=(2*temp-1);j++){
				System.out.print(num++ +" ");
			}
			temp--;
			System.out.println();
		}
	}
}
