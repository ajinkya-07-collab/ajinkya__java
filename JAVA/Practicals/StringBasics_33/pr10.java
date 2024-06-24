import java.util.*;

class pr10{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		if(str.isEmpty()){
			System.out.println("String is empty");
		}
		else{
			char lastChar=str.charAt(str.length()-1);
			System.out.println(lastChar);
		}
	}
}
