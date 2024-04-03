
import java.io.*;
class pr4{
       	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	        System.out.print("Enter Number of Rows : ");
	        int rows=Integer.parseInt(br.readLine());
	        for(int i=1;i<=rows;i++){
		        int ch1=96+rows;
		        int ch2=64+rows;
		        for(int j=1;j<=i;j++){
			        if(i%2==1){
					System.out.print((char)ch1+" ");
			        }
			        else{
				        System.out.print((char)ch2+" ");
			        }
			        ch1--;ch2--;
		       }
		      System.out.println();
	       }
	}
}

