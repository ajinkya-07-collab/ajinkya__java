
import java.util.*;

class forSum{
		
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;

		for(int i = 0;i<=n;i++){
			sum+=i;
		}

		System.out.println(sum);

		System.out.println("### TABLE ###");

		int table = sc.nextInt();
		

		for(int j = 1;j<=10;j++){
			
			System.out.println(table*j);
		}

	}
}
