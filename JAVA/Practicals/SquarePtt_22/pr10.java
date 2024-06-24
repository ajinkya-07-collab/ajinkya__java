
import java.util.*;
class pr10{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows : ");
		int rows=sc.nextInt();
		for(int i=1;i<=rows;i++){
			for(int sp=i;sp<rows;sp++){
				System.out.print(" "+" ");
			}
			int num=i;
			for(int j=1;j<=(2*i-1);j++){
				if(j<i){
        				System.out.print(num+" ");
					num--;
				}
				else{
					System.out.print(num+" ");
					num++;
				}
			}
			System.out.println();
		}
	}
}
