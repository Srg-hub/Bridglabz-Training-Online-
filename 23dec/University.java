public class University {
    
    public static void main(String[] args) {

        int m1 = 92;
        int m2 = 88;
        int m3 = 90;

        // Calculate percentage
        double percentage = (m1 + m2 + m3) / 3.0;

        // Convert percentage to 10-point score
        double score = percentage / 10.0;

        String standing;

        // Check whether any subject is below 40
        if (m1 < 40 || m2 < 40 || m3 < 40) {

            standing = "Fail";

        }
        else if (score >= 8.5
                && m1 >= 50
                && m2 >= 50
                && m3 >= 50) {

            standing = "First Division with Distinction";

        }
        else if (score >= 6.0) {

            standing = "First Division";

        }
        else if (score >= 4.0) {

            standing = "Pass";

        }
        else {

            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%%", percentage);

        System.out.printf(" | Score: %.2f/10", score);

        System.out.println(" | Standing: " + standing);
    }
}

