
import java.io.*;
class pr4{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Rows :");
		int rows=Integer.parseInt(br.readLine());
		int temp=rows;
		
		for(int i=1;i<=rows;i++){
         		
			 for(int j=1;j<=rows;j++){
				 if(j==1){
					 System.out.print((char)(64+temp)+" ");
					 
				 }
				 else{
					 System.out.print(temp+" ");
				 }
				 temp++;
			 }
			 System.out.println();
		}
	}
}

