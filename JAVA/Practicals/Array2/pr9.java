
import java.util.*;
class pr9{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements ");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		int min=0;
		for(int i=0;i<size-1;i++){
			if(arr[i]<arr[i+1]){
				int temp=arr[i];
				if(min<=temp){
				}
				else{
					min=temp;
				}
			}
			else{
				int temp=arr[i+1];
			        if(min<=temp){
				}
				else{
					min=temp;
				}
        		}
		}
		System.out.println("Minimun element in array is :"+min);
	}
}

