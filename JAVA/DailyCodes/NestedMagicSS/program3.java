//1 8 3 64 5 216


class Nested3{
	public static void main(String[]args){
		int num=1;
		for(int i=1;i<=6;i++){
			if(num%2==1){
				System.out.print(num+" ");
			}
			else{
				System.out.print(num*num*num+" ");
			}
			num++;
		}
		System.out.println();
	}
}

