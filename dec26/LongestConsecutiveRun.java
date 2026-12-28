package dec26;

import java.util.Arrays;

public class LongestConsecutiveRun {

    public static void main(String[] args) {

        int[] numbers = {100, 4, 200, 1, 3, 2};

 

        if (numbers.length == 0) {

            System.out.println("Longest Consecutive Run Length: 0");

            return;

        }

 

        // Sort the array in ascending order.

        Arrays.sort(numbers);

 

        int currentLength = 1;

        int longestLength = 1;

 

        for (int i = 1; i < numbers.length; i++) {

 

            // Ignore duplicate numbers.

            if (numbers[i] == numbers[i - 1]) {

                continue;

            }

 

            // Check whether the numbers are consecutive.

            if (numbers[i] == numbers[i - 1] + 1) {

                currentLength++;

            } else {

                currentLength = 1;

            }

 

            // Update the maximum streak length.

            if (currentLength > longestLength) {

                longestLength = currentLength;

            }

        }

 

        System.out.println("Longest Consecutive Run Length: "

                + longestLength);

    }

}
