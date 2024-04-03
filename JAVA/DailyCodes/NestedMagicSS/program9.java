//9 B 7 D 5 F 3 H 1


class Nested9{
	public static void main(String[]args){
		int num=1;
		for(int i=9;i>=1;i--){
			if(num%2==1){
				System.out.print(i+" ");
			}
			else{
				System.out.print((char) (num+64) +" ");
				
			}
			num++;
		}
		System.out.println();
	}
}

