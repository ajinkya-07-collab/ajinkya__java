


class Switch15{
	public static void main(String[]args){
		int x=3;
		int y=2;
		int num=x*y;
		if(x>=0 && y>=0){
			
			switch(num%2){
				case 0:
					System.out.println(num+" is EVEN");
					break;
				case 1:
					System.out.println(num+" is ODD");
					break;
				default:
					System.out.println("IN DEFAULT STATE");
			}
		}
		else{
			System.out.println(num+" is NEGATIVE");
			}
		}
}

