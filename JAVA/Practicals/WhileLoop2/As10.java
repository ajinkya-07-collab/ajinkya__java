
class As10{
	public static void main(String[]args){
		int num=9367924;
		int sum=0;
		int product=1;
		while(num>0){
			int rem=num%10;
			num=num/10;
			if(rem%2==1){
				sum=sum+rem;
			}
			else{
				product=product*rem;
			}
		}
		System.out.println("Sum of ODD digits : "+sum);
		System.out.println("PRODUCT of EVEN digits : "+product);
	}
}

