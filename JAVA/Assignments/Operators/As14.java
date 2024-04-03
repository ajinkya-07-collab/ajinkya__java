


class As14{
	public static void main(String[]args){
		int x=14;
		int y=22;
		System.out.println(++x + y++);//37
		System.out.println(x);//15
		System.out.println(y);//23
		System.out.println(x++ + ++y + ++x + ++x);//74
		System.out.println(x);//18
		System.out.println(y);//24
		System.out.println(y++ + ++x + ++x);//63
		System.out.println(x);//20
		System.out.println(y);//25
	}
}

		
