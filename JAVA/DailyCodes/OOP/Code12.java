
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

		System.out.println("Main method");

		System.out.println(x);

		System.out.println(y);

		fun();

		run();
	}

}
