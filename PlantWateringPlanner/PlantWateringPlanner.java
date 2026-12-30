import java.util.ArrayList;
import java.util.Scanner;

public class PlantWateringPlanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> plantNames = new ArrayList<>();
        ArrayList<Integer> wateringIntervals = new ArrayList<>();
        ArrayList<Integer> daysSinceWatered = new ArrayList<>();

        System.out.println("Plant Watering Planner");
        System.out.println("Enter done when you have added all your plants.");

        while (true) {
            System.out.print("\nPlant name: ");
            String plantName = scanner.nextLine();

            if (plantName.equalsIgnoreCase("done")) {
                break;
            }

            if (plantName.trim().isEmpty()) {
                System.out.println("Please enter a plant name.");
                continue;
            }

            int interval = getPositiveNumber(scanner, "Water every how many days? ");
            int days = getPositiveNumber(scanner, "How many days since you last watered it? ");

            plantNames.add(plantName);
            wateringIntervals.add(interval);
            daysSinceWatered.add(days);
        }

        if (plantNames.isEmpty()) {
            System.out.println("\nYou did not add any plants.");
        } else {
            int plantsToWater = 0;

            System.out.println("\nWatering plan:");

            for (int i = 0; i < plantNames.size(); i++) {
                int daysLeft = wateringIntervals.get(i) - daysSinceWatered.get(i);

                if (daysLeft <= 0) {
                    System.out.println(plantNames.get(i) + ": water today");
                    plantsToWater++;
                } else {
                    System.out.println(plantNames.get(i) + ": water in " + daysLeft + " day(s)");
                }
            }

            System.out.println("\nPlants to water today: " + plantsToWater);
        }

        scanner.close();
    }

    public static int getPositiveNumber(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                int number = Integer.parseInt(input);

                if (number > 0) {
                    return number;
                }

                System.out.println("Please enter a number greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
