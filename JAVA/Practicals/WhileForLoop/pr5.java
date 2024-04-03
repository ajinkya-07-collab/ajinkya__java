


class pr5{
	public static void main(String[]args){
		int num=1;
		int i=1;
		while(i<=4){
			int j=1;
			while(j<=4){
				if(num%2==1){
					System.out.print(num +" ");
					j++;
				}
				num++;
			}
			i++;
			System.out.println();
		}
	}
}

