package dec26;

public class PrimeBuikdingBlocks {
    public static void main(String[] args) {

        int number = 360;

        int n = number;

        boolean first = true;

 

        System.out.print("Prime Factors of " + number + ": [");

 

        for (int divisor = 2; divisor * divisor <= n; divisor++) {

            while (n % divisor == 0) {

                if (!first) System.out.print(", ");

                System.out.print(divisor);

                first = false;

                n /= divisor;

            }

        }

 

        if (n > 1) {

            if (!first) System.out.print(", ");

            System.out.print(n);

        }

 

        System.out.println("]");

    }
}
