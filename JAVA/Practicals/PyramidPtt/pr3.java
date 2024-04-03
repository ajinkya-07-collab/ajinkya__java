
import java.io.*;
class pr3{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter ROWS :");
		int rows=Integer.parseInt(br.readLine());
		int num=rows;

		for(int i=1;i<=rows;i++){

			for(int sp=i;sp<rows;sp++){
				System.out.print(" "+" ");
			}
			for(int j=1;j<=(i*2)-1;j++){
				System.out.print(num+" ");
			}
			num--;
			System.out.println();
		}
	}
}


