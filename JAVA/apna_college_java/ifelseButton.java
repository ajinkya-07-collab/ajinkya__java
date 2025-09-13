

import java.util.*;

class ifelseButton{
	
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		int button = sc.nextInt();

		/*if(button==1){
			System.out.println("Hello");
		}else if(button == 2) {
			System.out.println("Nmaste");
		}else{
			System.out.println("Bonjour");
		} */

		switch(button){
		
			case 1:
				System.out.println("Hello");
				break;
			case 2:
				System.out.println("Namste");
				break;
			case 3:

				System.out.println("Bonjour");
				break;
			default:
				System.out.println("Good Day");		
		}
	}

}
