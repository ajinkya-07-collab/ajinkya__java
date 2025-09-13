
import java.util.*;

class ifelseNumber{

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter value of A :");
		int a = sc.nextInt();
		System.out.print("Enter value of B :");
		int b = sc.nextInt();

		if(a==b){
			System.out.println("A equals B");
		}else{
			if(a>b){
				System.out.println("A is geater than B");
			}else{
				System.out.println("A is lesser than B");
			}
		}
	
	}
}
