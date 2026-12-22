public class D3Q9 {
    public static void main(String[] args) {

        double celsius = 38.0;

        double fahrenheit =
                celsius * 9.0 / 5.0 + 32.0;

        String status = celsius >= 37.5
                ? "Fever Alert"
                : "Normal Reading";

        System.out.printf("Celsius: %.2f C%n",
                celsius);

        System.out.printf("Fahrenheit: %.2f F%n",
                fahrenheit);

        System.out.println("Status: " + status);
    }
}

