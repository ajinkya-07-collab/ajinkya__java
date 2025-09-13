

import java.util.*;

class pr1 {

	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Rows :");

		int rows = sc.nextInt();
		
		System.out.print("Enter Cols :");

		int cols = sc.nextInt();

		int arr[][] = new int[rows][cols];

		System.out.println("Enter Elelments");

		for(int i = 0; i<arr.length; i++){

			for(int j = 0; j<arr.length; j++){

				arr[i][j] = sc.nextInt();

			}
		}
		
		System.out.println("Array Elelments Are ");

		for(int i = 0; i<arr.length; i++){

			for(int j = 0; j<arr.length; j++){

				System.out.print(arr[i][j]+"\t");

			}
			System.out.println();
		}
	}
}
