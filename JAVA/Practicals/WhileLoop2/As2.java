


class As2{
	public static void main(String[]args){
		int num=2569185;
		System.out.print("digits not divisible by 3 are : ");
		int temp=num;
		while(num>0){
			int rem=num%10;
			num=num/10;
			if(rem%3!=0){
				System.out.print(rem+ " ");
			}
		}
		System.out.println();
	}
}

