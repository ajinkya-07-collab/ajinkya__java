
class One{
	int x = 10;
	static int y = 20;
	void fun() {
		System.out.println("In Fun method");
	}

	static void run() {
		System.out.println("In run method");
	}
}

class Two{

	public static void main(String[]args){
		
		One obj = new One();

		System.out.println("Main method");

		System.out.println(obj.x);

		System.out.println(obj.y);

		obj.fun();

		obj.run();
	}

}
