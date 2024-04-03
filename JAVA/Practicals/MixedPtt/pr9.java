
import java.io.*;
class pr9{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter Rows: ");
		int rows=Integer.parseInt(br.readLine());
		int temp=rows;
		for(int i=1;i<=rows;i++){
			int num=1;
			int ch=64+temp;
			for(int j=rows;j>=i;j--){
				if(i%2==1){
         				System.out.print(num+" ");
			                num++;
				}
				else{
					System.out.print((char)ch+" ");
					ch--;

			
         			}
			}
			temp--;
			
			System.out.println();
		}
	}
}

