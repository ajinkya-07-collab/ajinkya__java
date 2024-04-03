


class pr3{
	public static void main(String[]args){
		int num = 8;
		if (num%2==0 && num>10){
			System.out.println(num+ "is even and greater than 10");
		}
		else if(num%2==1 && num>10){
			System.out.println(num+ "is odd and greater than 10");
		}
		else if(num%2==0 && num<10){
			System.out.println(num+ "is even and less than 10");
		}
		else if(num%2==1 && num<10){
			System.out.println(num+ "is odd and less than 10");
		}
		
		else if(num%2==0 && num==10){
			System.out.println(num+ "is even and equal to 10");
		}
		else if(num%2==1 && num==10){
			System.out.println(num+ "is odd and equal to 10");
		}
	}
}

