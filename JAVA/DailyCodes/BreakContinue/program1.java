


class Break1{
	public static void main(String[]args){
		for(int i =1;i<=40;i++){
			if(i%5==0 && i%7==0){
				break;   // if we get this condition then stop there dont print further or we can say loop ends at that point
			}
			System.out.println(i);
		}
	}
}


