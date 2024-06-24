

import java.io.*;
class pr3{
	public static void main(String[]args)throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int size= Integer.parseInt(br.readLine());
		char arr[]=new char[size];
		for(int i=0;i<size;i++){
			arr[i]=  (char)(br.read());
			br.skip(1);
		
		}
		for(int i=0;i<size;i++){

			if(arr[i]=='A' || arr[i]=='a' || arr[i]=='E' ||arr[i]=='e' || arr[i]=='I' || arr[i]=='i' || arr[i]=='O' || arr[i]=='o' || arr[i]=='U' || arr[i]=='u'){
				System.out.println("vowel "+arr[i]+" found at index "+i);
			}
		}
	}
}

