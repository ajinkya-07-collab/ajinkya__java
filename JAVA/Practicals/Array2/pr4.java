

import java.util.*;
class pr4{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements ");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter Element to search in Array ");
		int num=sc.nextInt();
		for(int i=0;i<size;i++){
			if(num==arr[i]){
				System.out.println(arr[i]+" found at index "+i);
			}
		}
	}
}


