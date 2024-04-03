//A 2 C 4 E 6 G 8 I


class Nested6{
	public static void main(String[]args){
		char ch='A';
		for(int i=1;i<=9;i++){
			if(i%2==1){
				System.out.print(ch+" ");
				ch++;
			}
			else{
				System.out.print(i+" ");
			}
			
		}
		System.out.println();
	}
}

