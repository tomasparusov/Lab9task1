public class Main {
    public static Integer generateException() {
        Integer number = null;
        return number;
    }
    public static void main(String[] args) {
        try {
            Integer value = generateException();
            value.toString(); // вызывает NullPointerException
        }
        catch (NullPointerException e) {
            System.out.println("The value is null!");
            System.out.println("Exception (toString): " + e.toString());

            System.out.println("\nStack trace:");
            e.printStackTrace();
        }
    }
}
