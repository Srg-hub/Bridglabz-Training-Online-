public class DiagonalSum {
    
    public static void main(String[] args) {

        int[][] arr = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int primarySum = 0;
        int secondarySum = 0;

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            // Primary diagonal
            primarySum += arr[i][i];

            // Secondary diagonal
            secondarySum += arr[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal: "
                + primarySum);

        System.out.println("Secondary Diagonal: "
                + secondarySum);
    }
}
