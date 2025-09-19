class type {
	public static void main(String[] args) {
		// creating and initializing custom character
		char a = 'G';

		// integer data type is generally used for numeric values
		int i = 89;

		// use byte and short if memory is a constraint
		byte b = 4;

		// this will give you error as number is larger than byte range
		// byte b1 = 7888888888;
		short s = 56;

		// this will give you error as number is larger than short range
		// short s1 = 8787878787878;

		// by default fraction number is double in java
		double d = 4.355453532;

		// for float use 'f' as suffix as standard
		float f = 4.7333434f;

		// long type for large integer values
		long l = 566666666L;

		// Printing all variable values
		System.out.println("char: " + a);
		System.out.println("int: " + i);
		System.out.println("byte: " + b);
		System.out.println("short: " + s);
		System.out.println("double: " + d);
		System.out.println("float: " + f);
		System.out.println("long: " + l);
	}
}

class type1 {
	public static void main(String args[]) {
		double pi = 3.141592653589793238;
		double an = 6.02214179e23;
		System.out.println("Value of pi: " + pi);
		System.out.println("Avogadro's number: " + an);
	}
}

public class type2 {
	public static void main(String args[]) {
		String n = "Anup";
		String m = "Welcome to Java Programming";
		System.out.println("Name: " + n);
		System.out.println("Message: " + m);
	}
}

