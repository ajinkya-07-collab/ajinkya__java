
import java.util.*;
class pr9{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows : ");
		int rows=sc.nextInt();
		for(int i=1;i<=rows;i++){
			int num=2*rows-1;
			for(int sp=i;sp<rows;sp++){
				System.out.print(" "+" ");
				num--;
			}
			for(int j=1;j<=(2*i-1);j++){
				System.out.print(num+" ");
				num--;
			}
			System.out.println();
		}
	}
}
