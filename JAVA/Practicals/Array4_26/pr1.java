

import java.util.*;
class pr1{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Emter Array Size ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<size;i++){
			sum+=arr[i];
		}
		int avg=sum/size;
		System.out.print("Array Elements Average is :"+avg);
		System.out.println();
	}
}

	

