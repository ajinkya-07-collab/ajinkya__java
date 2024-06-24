
import java.util.*;
class pr9{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows : ");
		int rows=sc.nextInt();
		int temp1=rows;
		
		for(int i=1;i<=rows;i++){
			int temp=rows;
			for(int sp=1;sp<i;sp++){
				System.out.print(" "+"\t");
				temp--;
			}

			for(int j=1;j<=(2*temp1-1);j++){
				if(j<temp1){
        				System.out.print(temp+"\t");
					temp--;
				}
				else{
					System.out.print(temp+"\t");
					temp++;
				}
			}
			System.out.println();
			temp1--;
			
		}
	}
}
