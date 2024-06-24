
import java.util.*;
class pr6{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements ");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		int product=1;
		for(int i=0;i<size;i++){
			if(i%2==1){
				product*=arr[i];
			}
		}
		System.out.println("Product of odd index elements :"+product);
	}
}

