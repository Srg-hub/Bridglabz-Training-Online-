
public class D2Q3 {
    public static void main(String[] args) {

        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int[] rowSum = new int[3];
        int[] colSum = new int[3];

        // Calculate both sums simultaneously
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                rowSum[i] += marks[i][j];

                colSum[j] += marks[i][j];
            }
        }

        // Print student averages
        for (int i = 0; i < 3; i++) {

            double avg = (double) rowSum[i] / 3;

            System.out.printf("Student %d Avg: %.2f%n",
                    i + 1, avg);
        }

        // Print subject averages
        for (int j = 0; j < 3; j++) {

            double avg = (double) colSum[j] / 3;

            System.out.printf("Subject %d Avg: %.2f%n",
                    j + 1, avg);
        }
    }
}
