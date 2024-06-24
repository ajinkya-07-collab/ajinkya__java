

import java.util.*;
class pr2{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("Specific number ");
		int num=sc.nextInt();
		for(int i=0;i<size;i++){
			if(num==arr[i]){
				System.out.println("num "+num+" fisrt occured at index "+i);
			}
		
		}
		
			
		}
	}


