public class D3Q1 {
    public static void main(String[] args) {

        double income = 1400000;

        double tax = 0;

        // Slab 1: 0 to 3 lakh
        tax += Math.max(0,
                Math.min(income, 300000) - 0) * 0.00;

        // Slab 2: 3 lakh to 7 lakh
        tax += Math.max(0,
                Math.min(income, 700000) - 300000) * 0.05;

        // Slab 3: 7 lakh to 12 lakh
        tax += Math.max(0,
                Math.min(income, 1200000) - 700000) * 0.10;

        // Slab 4: Above 12 lakh
        tax += Math.max(0, income - 1200000) * 0.15;

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double takeHome = income - totalTax;

        System.out.printf("Base Tax: Rs %.2f%n", tax);
        System.out.printf("Cess (4%%): Rs %.2f%n", cess);
        System.out.printf("Total Tax: Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home: Rs %.2f%n", takeHome);
    }
}

