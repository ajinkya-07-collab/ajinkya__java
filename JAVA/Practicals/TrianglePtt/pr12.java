
import java.io.*;
class pr12{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Number of Rows : ");
		int rows=Integer.parseInt(br.readLine());
	        //int num=64;	
		for(int i=1;i<=rows;i++){
			int ch=64+i;
			for(int j=rows;j>=i;j--){
				if(rows%2==0){
					if(ch%2==1){
						System.out.print(ch +" ");
					}
				       	else{
					       	System.out.print((char)ch +" ");
				        }
				}
				else{
					if(ch%2==1){
						System.out.print((char)ch +" ");
					}
				       	else{
						System.out.print(ch +" ");
					}
				}

				ch++;
		
				}
				
			System.out.println();
		}
	}
}

			
