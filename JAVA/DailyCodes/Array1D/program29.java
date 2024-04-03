
import java.util.*;
class Array29{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size : ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int sum=0;
		System.out.println("Size of an Array : "+arr.length);
		for(int i=0;i<arr.length;i++){
			System.out.print("Enter Element: ");
			arr[i]=sc.nextInt();
			sum+=arr[i];
		}
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
		System.out.print("SUM OF ARRAY ELEMENT : "+sum);
		System.out.println();

	}
}
