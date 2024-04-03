


import java.util.*;
class pr1{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Array Size : ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements");
		int count=0;
		for(int i=0;i<arr.length;i++){
			arr[i]=sc.nextInt();
		}
		System.out.print("Even Elements are : ");
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2==0){
				System.out.print(arr[i]+" ");
				count++;
			}
		}
		System.out.println();
		System.out.println("Count of Even Elements : "+count);
		
	}
}


