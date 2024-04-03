/*a b c
 * a b c
 * a b c
 */


class Nested15{
	public static void main(String[]args){
		
		for(int i=1;i<=3;i++){
			char ch='a';
			for(int j=1;j<=3;j++){
				System.out.print(ch+" ");
				ch++;
			}
			System.out.println();
		}
	}
}

