public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator(); // Цей клас підтягнеться з бібліотеки

        System.out.println("2 + 2 = " + calc.add(2, 2));
        System.out.println("10 - 5 = " + calc.subtract(10, 5));
        System.out.println("4 * 3 = " + calc.multiply(4, 3));
        System.out.println("20 / 4 = " + calc.divide(20, 4));
    }
}