


class pr9{
	public static void main(String[]args){
		int num=214367689;
		int Ecount=0;
		int Ocount=0;
		while(num>0){
			int rem=num%10;
			num=num/10;
			if(rem%2==0){
				Ecount++;
			}
			else{
				Ocount++;
			}
		}

			System.out.println("Even Count : "+Ecount);
			System.out.println("Odd Count : "+Ocount);
		
	}
}


