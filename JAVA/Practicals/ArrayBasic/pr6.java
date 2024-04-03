
import java.io.*;
class pr6{
	public static void main(String[]args)throws IOException{
		
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("Enter Array Size : ");
		int size=Integer.parseInt(br.readLine());
		
		char []charArr=new char[size];
		
		System.out.println("Enter Elements of Array size "+size);
		
		for(int i=0;i<size;i++){
		
			charArr[i]=(char)(br.read());
			br.skip(1);
		}
		System.out.println("Elements from Array :");
		for(int i=0;i<size;i++){
			System.out.println(i + "th ele:- "+ charArr[i]);
			
		}
	
		
	}
}

