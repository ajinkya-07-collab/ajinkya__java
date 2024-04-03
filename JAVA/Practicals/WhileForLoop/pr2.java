


class pr2{
	public static void main(String[]args){
		int num=150;
		while(num<198){
			int square=num*num;
			if(square%2==1){
				System.out.print(num+" ");
			}
			num++;
		}
		System.out.println();
	}
}

