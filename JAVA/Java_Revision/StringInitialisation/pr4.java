

//SCP === String constant pool


class pr4{

	public static void main(String[] args){

		String str1 = "Shashi"; //stored in scp on heap

		System.out.println(System.identityHashCode(str1));

		String str2 = new String("Shashi"); // stored on heap as new object

		System.out.println(System.identityHashCode(str2));

		String str3 = "Shashi"; // on scp unique string are stored same reference as str1
		
		System.out.println(System.identityHashCode(str3));
		
		String str4 = new String("Shashi"); //again new object will be created on heap

		System.out.println(System.identityHashCode(str4));
	}
}


