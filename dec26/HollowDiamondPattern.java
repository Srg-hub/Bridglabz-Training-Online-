package dec26;

public class HollowDiamondPattern {

    public static void main(String[] args) {

        int halfHeight = 4;

 

        // Print the upper half, including the middle row.

        for (int row = 1; row <= halfHeight; row++) {

 

            // Print leading spaces.

            for (int space = 1; space <= halfHeight - row; space++) {

                System.out.print(" ");

            }

 

            // Print the left boundary star.

            System.out.print("*");

 

            // Print inner spaces and the right boundary star.

            if (row > 1) {

                for (int space = 1; space <= 2 * row - 3; space++) {

                    System.out.print(" ");

                }

                System.out.print("*");

            }

 

            System.out.println();

        }

 

        // Print the lower half in reverse order.

        for (int row = halfHeight - 1; row >= 1; row--) {

 

            for (int space = 1; space <= halfHeight - row; space++) {

                System.out.print(" ");

            }

 

            System.out.print("*");

 

            if (row > 1) {

                for (int space = 1; space <= 2 * row - 3; space++) {

                    System.out.print(" ");

                }

                System.out.print("*");

            }

 

            System.out.println();

        }

    }
}
