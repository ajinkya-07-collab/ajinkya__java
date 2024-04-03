
import java.io.*;
class pr9{
	public static void main(String[]args)throws IOException{
        	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
         	System.out.print("Enter Size : ");
        	int size=Integer.parseInt(br.readLine());
        	int arr[]=new int[size];
        	System.out.println("Elements of Array are : ");
        	for(int i=0;i<arr.length;i++){
			System.out.print(i+"th Elements is :");
        		arr[i]=Integer.parseInt(br.readLine());
        	}
         	for(int i=0;i<arr.length;i++){
         	  	if(i%2==1){
          			System.out.println(arr[i]+" is an ODD index Number");
         		}
        	}
        }
}


