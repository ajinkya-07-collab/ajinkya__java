


class As7{
	public static void main(String[]args){
		int num = 100;
		num--; //99//01100011
		System.out.println(num<<1);//00000000000000000000000011000110//198
		num = num>>>1;//00110001//49
		num+=3;
		System.out.println(num);//52
	}
}

