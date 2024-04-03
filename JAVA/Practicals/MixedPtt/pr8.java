
import java.io.*;
class pr8{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Rows: ");
		int rows=Integer.parseInt(br.readLine());
		int sum=0;
		for(int i=1;i<=rows;i++){
                        sum+=i;
		}
			for(int i=1;i<=rows;i++){
				for(int j=rows;j>=i;j--){
					System.out.print((char)(64+sum)+" ");
				        sum--;
			
         			}
			
			System.out.println();
		}
	}
}

