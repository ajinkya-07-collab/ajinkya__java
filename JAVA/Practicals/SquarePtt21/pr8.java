
import java.io.*;
class pr8{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Rows :");
		int rows=Integer.parseInt(br.readLine());
		int temp=rows;
		//int ch=64+temp;
		for(int i=1;i<=rows;i++){
			int ch=64+temp;
         		
			 for(int j=1;j<=rows;j++){
				 if(i%2==1){
					 if(j%2==1){
           					 System.out.print("#"+" ");
					 }
					 else{
						 System.out.print((char)ch+" ");
						 ch--;
					 }
				 }
				 else{
					 if(j%2==1){
        					 System.out.print((char)ch+" ");
						 ch--;
					 }
					 else{
						 System.out.print("#"+" ");
					 }

				 }
				 
			 }
			 
			 System.out.println();
		}
	}
}

