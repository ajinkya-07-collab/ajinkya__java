
import java.io.*;
class pr2{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Array Size : ");
		int size=Integer.parseInt(br.readLine());
		int []arr=new int[size];
		System.out.println("Enter Elements of Array size "+size);
		for(int i=0;i<arr.length;i++){
			System.out.print(i+" th Element : ");
			arr[i]=Integer.parseInt(br.readLine());
			
		}
		System.out.println("Even Elements from Array :");
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2==0){
        			System.out.println(arr[i]);
			}
		}
	
		
	}
}


