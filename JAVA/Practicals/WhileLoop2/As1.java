


class As1{
	public static void main(String[]args){
		int num=2569185;
		int temp=num;
		System.out.print("Digits divisible by 2 in "+num+" are ");
		while(num>0){
			int rem=num%10;
			num=num/10;
			if(rem%2==0){
				System.out.print(rem+" ");
			}
		}
		System.out.println();
	}
}


