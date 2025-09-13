
import java.util.*;

class pr3{

	public static void main(String[]args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Array Size : ");

		int size = sc.nextInt();

		int arr[] = new int[size];
		
		System.out.println("Enter Array Elements of size "+size);

		for(int i=0;i<size;i++){

			arr[i]=sc.nextInt();

		}
		
		System.out.print("Specific number : ");

		int num = sc.nextInt();

		int count = 0;

		for(int i=0;i<size;i++){

			if(num==arr[i]){

				count++;

			}

		}
		System.out.println("Number "+num+" found "+count+" times in an array");
	}
}

