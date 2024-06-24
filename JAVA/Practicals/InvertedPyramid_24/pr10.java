
import java.util.*;
class pr10{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Rows : ");
		int rows=sc.nextInt();
		int temp=rows;
		for(int i=1;i<=rows;i++){
			for(int sp=1;sp<i;sp++){
				System.out.print(" "+"\t");
			}
			for(int j=1;j<=(2*temp-1);j++){
				if(i%2==1){
         				if(j%2==1){
          					System.out.print("1"+"\t");
         				}
        				else{
           					System.out.print("0"+"\t");
	         			}
				}
				else{
         				if(j%2==1){
          					System.out.print("1"+"\t");
         				}
        				else{
           					System.out.print("0"+"\t");
	         			}
				}
			}
			temp--;
			System.out.println();
		}
	}
}
