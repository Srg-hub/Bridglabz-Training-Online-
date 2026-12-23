
import java.util.ArrayList;

public class Primeno {
    public static void main(String[] args) {

        int start = 10;
        int end = 30;

        ArrayList<Integer> primes = new ArrayList<>();

        for (int num = start; num <= end; num++) {

            boolean isPrime = true;

            for (int i = 2; i * i <= num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                primes.add(num);
            }
        }

        System.out.println("Primes (10-30): " + primes
                + " | Count: " + primes.size());
    }
}
