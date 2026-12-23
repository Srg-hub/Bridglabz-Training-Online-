public class ThermostatSelector {
    
    public static void main(String[] args) {

        char season = 'S';
        double temperature = 26;

        String seasonName;
        String mode;

        // Check season
        if (season == 'S') {

            seasonName = "Summer";

            if (temperature > 28) {
                mode = "High Cool";
            }
            else if (temperature >= 23) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }

        }
        else if (season == 'W') {

            seasonName = "Winter";

            if (temperature < 16) {
                mode = "High Heat";
            }
            else if (temperature <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }

        }
        else {

            System.out.println("Invalid Season");
            return;
        }

        System.out.println(
                "Season: " + seasonName
                + " | Temp: " + temperature
                + " C -> Mode: " + mode);
    }
}

