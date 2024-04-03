


class pr7{
	public static void main(String[]args){
		int num=93079224;
		int count=0;
		while(num>0){
			int rem=num%10;
			num=num/10;
			count++;
		}
		System.out.println("Count of digits : "+count);
	}
}

