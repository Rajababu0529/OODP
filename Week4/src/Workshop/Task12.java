package Workshop;

public class Task12 {

	static int divide(int num) {
        try {
            return 10 / num;
        } catch (ArithmeticException e) {
            return 0;
        } finally {
            System.out.println("Finally block executed.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Result: " + divide(0));
        System.out.println("Result: " + divide(2));
    }
}
