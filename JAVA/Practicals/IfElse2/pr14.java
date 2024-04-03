


class pr14{
	public static void main(String[]args){
		double pct= 86.25;
		if(pct>85){
			System.out.println("MEDICAL");
		}
		else if(pct<=85 && pct>75){
			System.out.println("ENGINEERING");
		}
		else if(pct<=75 && pct>=65){
			System.out.println("PHARMACY ");
		}
		else{
			System.out.println("ANY OTHER FIELD");
		}
	}
}

