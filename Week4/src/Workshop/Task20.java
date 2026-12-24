package Workshop;

public class Task20 {

	static void convertNumber() throws Exception {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            throw new Exception("Number conversion failed.", e);
        }
    }

    public static void main(String[] args) {
        try {
            convertNumber();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
