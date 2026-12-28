public class Logicaloperator {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        System.out.println("Logical AND = " + (a > b && a != b));
        System.out.println("Logical OR = " + (a < b || a != b));
        System.out.println("Logical NOT = " + !(a > b));

    }
}