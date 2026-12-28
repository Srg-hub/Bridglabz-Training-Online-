package dec26;

public class MagicSqChecker {
    public static void main(String[] args) {

        int[][] grid = {

            {8, 1, 6},

            {3, 5, 7},

            {4, 9, 2}

        };

 

        int target = grid[0][0] + grid[0][1] + grid[0][2];

        boolean isMagic = true;

 

        // Check row sums.

        for (int i = 0; i < 3; i++) {

            int sum = 0;

            for (int j = 0; j < 3; j++) {

                sum += grid[i][j];

            }

            if (sum != target) {

                isMagic = false;

                break;

            }

        }

 

        // Check column sums.

        if (isMagic) {

            for (int j = 0; j < 3; j++) {

                int sum = 0;

                for (int i = 0; i < 3; i++) {

                    sum += grid[i][j];

                }

                if (sum != target) {

                    isMagic = false;

                    break;

                }

            }

        }

 

        // Check both diagonal sums.

        if (isMagic) {

            int diagonal1 = 0;

            int diagonal2 = 0;

            for (int i = 0; i < 3; i++) {

                diagonal1 += grid[i][i];

                diagonal2 += grid[i][2 - i];

            }

            if (diagonal1 != target || diagonal2 != target) {

                isMagic = false;

            }

        }

 

        if (isMagic) {

            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");

        } else {

            System.out.println("Magic Square Check: Not Magic");

        }

    }
}
