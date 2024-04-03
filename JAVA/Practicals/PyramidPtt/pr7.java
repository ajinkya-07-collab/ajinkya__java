
import java.io.*;
class pr7{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter ROWS :");
		int rows=Integer.parseInt(br.readLine());
                int num=1;
		char ch='A';
		for(int i=1;i<=rows;i++){

			for(int sp=i;sp<rows;sp++){
				System.out.print(" "+" ");
			}
			for(int j=1;j<=(i*2)-1;j++){
				if(i%2==1){
         				System.out.print(num+" ");
				}
				else{
					System.out.print(ch+" ");
				}
				
			}
			num++;ch++;
			System.out.println();
		}
	}
}


