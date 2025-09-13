//code 38 previous learned concept arg and para passing//

class Xyz {

	static void fun() {

		System.out.println("In fun");

	}

}

class Demo {

	static void run() {

		System.out.println("in run");

	}

	public static void main(String[]args) {

		run();
		Xyz.fun();
	}
}
