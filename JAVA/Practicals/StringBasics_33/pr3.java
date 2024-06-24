
import java.io.*;
class pr3{
	public static void main(String[]rags)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		int size=Integer.parseInt(br.readLine());
		char arr[]=new char[size];
		int i=0;
		for(i=0;i<size;i++){
			arr[i]=(char)(br.read());
			br.skip(1);
		}
		System.out.println(arr);
		for(i=0;i<size;i++){
			System.out.println(arr[i]);
		}
	}
}
