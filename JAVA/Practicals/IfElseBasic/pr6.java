


class pr6{
	public static void main(String[]args){
		int num = 15;
		if(num%3==0 && num%7==0){
			System.out.println(num+" is Divisible by 7 and 3");
		}
		else if(num%3==0){
			System.out.println(num+" is  Divisible by 3");
		}
		else if(num%7==0){
			System.out.println(num+"is divisible by 7");
		}
		else{
			System.out.println("nor divisible by 3 nor by 7");
		}
	}
}



