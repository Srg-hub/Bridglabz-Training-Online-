//BRUTE FORCE
// public class Day2Q1 {
//     public static void main(String[] args) {

//         int[] units = {180, 220, 195, 310, 275, 200};

//         int sum = 0;

//         // Calculate total
//         for (int i = 0; i < units.length; i++) {
//             sum += units[i];
//         }

//         double average = (double) sum / units.length;

//         // Find maximum usage
//         int max = units[0];
//         int peakMonth = 1;

//         for (int i = 0; i < units.length; i++) {
//             if (units[i] > max) {
//                 max = units[i];
//                 peakMonth = i + 1;
//             }
//         }

//         // Count above-average months
//         int count = 0;

//         for (int i = 0; i < units.length; i++) {
//             if (units[i] > average) {
//                 count++;
//             }
//         }

//         System.out.printf("Average: %.2f units%n", average);
//         System.out.println("Peak Month: Month " + peakMonth
//                 + " (" + max + " units)");
//         System.out.println("Above-Average Months: " + count);
//     }
// }


//Optimal approach
public class Day2Q1 {
    public static void main(String[] args) {

        int[] units = {180, 220, 195, 310, 275, 200};

        int sum = 0;
        int max = units[0];
        int peakMonth = 1;

        // First pass: Sum and maximum
        for (int i = 0; i < units.length; i++) {

            sum += units[i];

            if (units[i] > max) {
                max = units[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) sum / units.length;

        // Second pass: Above-average count
        int count = 0;

        for (int i = 0; i < units.length; i++) {
            if (units[i] > average) {
                count++;
            }
        }

        System.out.printf("6-Month Average: %.2f units%n", average);
        System.out.println("Peak Month: Month " + peakMonth
                + " (" + max + " units)");
        System.out.println("Above-Average Months: " + count);
    }
}
