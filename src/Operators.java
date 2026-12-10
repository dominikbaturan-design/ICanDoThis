import com.sun.java_cup.internal.runtime.Scanner;

public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Scanner in = new Scanner();
//		Have the user enter a number, like 22
		System.out.print("print 22");
		int num1 = in.nextInt();
//		Subtract one from it,  22 – 1 = 21
		num1 = num1 - 1;
//		Multiply it with three. (21 x 3 = 63)
		num1 = num1*3;
//		Add 12 to this number. (63 + 12 = 75)
		num1 = num1 + 12;
//		Divide it with three. (75 / 3 = 25)
		num1 = num1/3;
//		Now add 5 to the above number. (25 + 5 – 30)
		num1 = num1 + 5;
//		Subtract the original number from the sum. (30 – 22 = 8)
		num1 = num1 - 22;
//		Print out the solution. It should be 8 no matter what they started with!
System.out.print(+num1);
	}

}
