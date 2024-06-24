
import java.util.*;
class pr7{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows : ");
		int rows=sc.nextInt();
		int temp=rows;
		for(int i=1;i<=rows;i++){
			for(int sp=1;sp<i;sp++){
				System.out.print(" "+" ");
			}
			char ch='A';
			for(int j=1;j<=(2*temp-1);j++){
				if(j<temp){
        				System.out.print(ch+" ");
					ch++;
				}
				else{
					System.out.print(ch+" ");
					ch--;
				}
			}
			temp--;
			System.out.println();
		}
	}
}
