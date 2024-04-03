
import java.io.*;
class pr10{
	public static void main(String[]args)throws IOException{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

		System.out.print("Enter Array Size :");
		int size=Integer.parseInt(br.readLine());

		String []arr=new String[size];

		System.out.println("Enter TEAMS ");

		for(int i=0;i<arr.length;i++){

			arr[i]=br.readLine();
			System.out.println("IPL TEAM : "+arr[i]);

		}
		//System.out.println("IPL TEAMS : ");

		//for(int j=0;j<arr.length;j++){

		//	System.out.println(arr[j]);
		//}
	}
}



