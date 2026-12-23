public class HotelRoom {
    
    public static void main(String[] args) {

        char room = 'D';

        int nights = 3;

        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double baseRate;

        // Determine room rate
        switch (room) {

            case 'S':
                baseRate = 2500;
                break;

            case 'D':
                baseRate = 4000;
                break;

            case 'U':
                baseRate = 7000;
                break;

            default:
                System.out.println("Invalid Room Type");
                return;
        }

        // Apply peak season increase
        double nightlyRate = peakSeason
                ? baseRate * 1.25
                : baseRate;

        // Add weekend charge
        if (weekend) {
            nightlyRate += 500;
        }

        // Add breakfast charge
        if (breakfast) {
            nightlyRate += 350;
        }

        // Calculate total bill
        double total = nightlyRate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n",
                nightlyRate);

        System.out.printf("%d-Night Total: Rs %.2f%n",
                nights, total);
    }
}

