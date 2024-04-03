
import java.io.*;
class pr3{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Array Size : ");
		int size=Integer.parseInt(br.readLine());
		int []arr=new int[size];
		int sum=0;
		System.out.println("Enter Elements of Array size "+size);
		for(int i=0;i<arr.length;i++){
			System.out.print(i+" th Element : ");
			arr[i]=Integer.parseInt(br.readLine());
			
		}
		for(int i=0;i<arr.length;i++){
			if(arr[i]%2==1){
				sum+=arr[i];
        			
			}
		}
		System.out.println("Sum of ODD elements : "+sum);
	
		
	}
}

