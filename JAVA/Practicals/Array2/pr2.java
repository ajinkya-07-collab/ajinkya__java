
import java.util.*;
class pr2{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Array Size : ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements");
		int sum=0;
		for(int i=0;i<arr.length;i++){
			arr[i]=sc.nextInt();
		}
		System.out.print("Elements divisible by 3: ");
		for(int i=0;i<arr.length;i++){
			if(arr[i]%3==0){
				System.out.print(arr[i]+" ");
				sum+=arr[i];
			}
		}
		System.out.println();
		System.out.println("Sum of Elements divisible by 3 : "+sum);
		
	}
}


