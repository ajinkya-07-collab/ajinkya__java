
import java.io.*;
class pr10{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter NUM: ");
		long num=Long.parseLong(br.readLine());
		long rev=0l;
		while(num>0){
			long rem=num%10;
			rev=rev*10+rem;
			num/=10;
		}
		//System.out.println("Reverse of NUM is :"+rev);
		while(rev>0){
			long rem=rev%10;
			rev/=10;
			if(rem%2==1){
				System.out.print(rem*rem+",");
			}
		}
		System.out.println();
	}
}


