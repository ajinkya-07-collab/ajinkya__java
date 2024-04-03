


class pr13{
	public static void main(String[]args){
		char ch = 'a';
		if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
			System.out.println(ch+" is a VOWEL");
		}
		else if(ch>='a' && ch<='z'){
			System.out.println(ch+" is LOWERCASE");
		}
		else if(ch>='A' && ch<='Z'){
			System.out.println(ch+" is UPPERCASE");
		}
		else{
			System.out.println("NOT AN ALPHABET");
		}
	}
}


