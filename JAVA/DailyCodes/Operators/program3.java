

class Unary3{
	public static void main(String[]args){
		int x = 10; 
		System.out.println(++x);   /*internal = int preIncr(x){		
		                                            x=x+1;
					                    return x;}*/
                System.out.println(--x);   /*int preDrc(x){
			                            x=x-1;
			                            return x;}  take updated value of x*/
	}
}

						    
