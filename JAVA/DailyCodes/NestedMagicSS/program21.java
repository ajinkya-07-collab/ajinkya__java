//1 2 3 4 
//4 3 2 1
//1 2 3 4 
//4 3 2 1


class Nested21{
	public static void main(String[]args){
		for(int i=1;i<=4;i++){
			int num=4;
			for(int j=1;j<=4;j++){
				if(i%2==1){
					System.out.print(j+" ");
				}
				else{
					System.out.print(num--+" ");
				}
			}
			System.out.println();
		}
	}
}

