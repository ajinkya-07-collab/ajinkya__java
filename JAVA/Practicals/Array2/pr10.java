
import java.util.*;
class pr10{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements ");
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		int max=0;
		for(int i=0;i<size-1;i++){
			if(arr[i]>arr[i+1]){
				int temp=arr[i];
				if(max>=temp){
				}
				else{
					max=temp;
				}
			}
			else{
				int temp=arr[i+1];
			        if(max>=temp){
				}
				else{
					max=temp;
				}
        		}
		}
		System.out.println("Maximum element in array is :"+max);
	}
}

