public class Q5{
	
	public static int add(int a, int b) {
		return a + b;
	}
	public static int multiply(int a, int b) {
		return a * b;
	}
	public static int square(int a) {
		return a * a;
	}
	
	public static void main(String[] args) {
		
		int part1 = multiply(3, 4);
        int part2 = multiply(5, 7);
        int part3 = add(part1, part2);
        int result1 = square(part3);

        System.out.println("Result of (3 * 4 + 5 * 7)^2 = " + result1);

        int value1 = add(4, 7);
        int value2 = add(8, 3);
        int result2 = add(square(value1), square(value2));

        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 = " + result2);
	}
}
