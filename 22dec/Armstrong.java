
public class Armstrong {
    public static void main(String[] args) {

        int[] numbers = {153, 240, 370};

        for (int num : numbers) {

            int original = num;
            int sum = 0;

            while (num > 0) {

                int digit = num % 10;

                sum += digit * digit * digit;

                num = num / 10;
            }

            if (sum == original) {
                System.out.println(original + " -> Special Match");
            }
            else {
                System.out.println(original + " -> Regular");
            }
        }
    }
}
