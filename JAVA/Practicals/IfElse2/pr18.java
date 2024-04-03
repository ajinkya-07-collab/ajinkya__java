


class pr18{
	public static void main(String[]args){
		float pct = 85.56f;
		if(pct>=75){
			System.out.println("Passed:1st CLASS with distinction");
		}
		else if(pct<75 && pct >=65){
			System.out.println("Passed:1st CLASS");
		}
		else if(pct<65 && pct>=55){
			System.out.println("Passed:2nd CLASS");
		}
		
		else if(pct<55 && pct>=45){
			System.out.println("Passed:3rd CLASS");
		}
		
		else if(pct<45 && pct>=35){
			System.out.println("Passed");
		}
		else{
			System.out.println("FAIL");
		}
	}
}

