
class As6{
	public static void main(String[]args){
		int num=234;
		int product=1;
		while(num>0){
			int rem=num%10;
			num=num/10;
			product=product*rem;
		}
		
		System.out.println("Product of digits is "+product);
	}
}

