
import java.io.*;
class pr8{
	public static void main(String[]args)throws IOException{
        	BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
         	System.out.print("Enter empCount : ");
        	int empCount=Integer.parseInt(br.readLine());
        	int empAge[]=new int[empCount];
        	//System.out.println("Elements of Array are : ");
        	for(int i=0;i<empAge.length;i++){
        		empAge[i]=Integer.parseInt(br.readLine());
        	}
		System.out.println("Age of Company Employees : ");
         	for(int i=0;i<empAge.length;i++){
          			System.out.println(empAge[i]);
         		
        	}
        }
}


