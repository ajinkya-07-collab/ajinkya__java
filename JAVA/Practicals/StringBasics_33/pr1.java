

import java.io.*;

class pr1{

	public static void main(String[]args)throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Array Size:");
		int size = Integer.parseInt(br.readLine());
		char arr[]=new char[size];
		for(int i=0;i<size;i++){
			arr[i]= (char)(br.read());
			br.skip(1);
		}
		System.out.println(arr);
	}
}

