public class D2Q5 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5, 6};

        int n = arr.length + 1;

        // Calculate expected sum
        int expectedSum = n * (n + 1) / 2;

        // Calculate actual sum
        int actualSum = 0;

        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }

        // Find missing number
        int missing = expectedSum - actualSum;

        System.out.println(
                "Missing Seal Number: " + missing);
    }
}
