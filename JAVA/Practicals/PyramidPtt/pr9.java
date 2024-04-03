
import java.io.*;
class pr9{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter ROWS :");
		int rows=Integer.parseInt(br.readLine());

		for(int i=1;i<=rows;i++){

			for(int sp=i;sp<rows;sp++){
				System.out.print(" "+" ");
			}
			int ch1=65;
			int ch2=97;

			for(int j=1;j<=(i*2)-1;j++){
				if(i%2==1){
         				if(j<i){
                 				System.out.print((char)ch1+" ");
        					ch1++;
        				}
				        else{
					        System.out.print((char)ch1+" ");
					        ch1--;
					}
				}
				else{
         				if(j<i){
                 				System.out.print((char)ch2+" ");
        					ch2++;
        				}
				        else{
					        System.out.print((char)ch2+" ");
					        ch2--;
					}

				}
			}
			System.out.println();
		}
	}
}

