

import java.util.*;

class pr3 {

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Array Size :");

		int size = sc.nextInt();

		int arr[] = new int[size];
		
		System.out.println("Enter Elements");

		for(int i = 0; i<size; i++){

			arr[i]=sc.nextInt();

		}
		System.out.println("Array ELements Are ");

		for(int i = 0; i<size; i++){

			System.out.println(arr[i]);

		}

		int sum = 0;
		
		for(int i = 0; i<size; i++){

			sum+=arr[i];

		}

		System.out.println("Array ELements SUM is : "+sum);


	}
}


