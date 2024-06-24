
import java.util.*;
class pr4{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows :");
		int rows=sc.nextInt();
		for(int i=1;i<=rows;i++){
			int ch=64+i;
			int ch1=96+i;
			for(int sp=1;sp<i;sp++){
				System.out.print(" "+" ");
			}
			for(int j=i;j<=rows;j++){
				if(rows%2==1){
        				System.out.print((char)ch++ +" ");
				}
				else{
					System.out.print((char)ch1++ +" ");
				}
			}
			System.out.println();
		}
		
	}
}

