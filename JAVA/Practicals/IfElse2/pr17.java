


class pr17{
	public static void main(String[]args){
		double SP=1000;
		double CP=1200;
		if(SP==CP){
			System.out.println("NO PROFIT NO LOSS");
		}
		else if(SP>CP){
			System.out.println("PROFIT OF "+(SP-CP));
		}
		else{
			System.out.println("LOSS OF "+ (SP-CP));
		}
	}
}

