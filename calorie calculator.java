import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age (years): ");
        int age = sc.nextInt();

        System.out.print("Enter your weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter your height (cm): ");
        double height = sc.nextDouble();

        System.out.print("Enter your gender (M/F): ");
        char gender = sc.next().charAt(0);

        System.out.println("\nSelect your activity level:");
        System.out.println("1. Sedentary (little or no exercise)");
        System.out.println("2. Lightly active (light exercise/sports 1-3 days/week)");
        System.out.println("3. Moderately active (moderate exercise/sports 3-5 days/week)");
        System.out.println("4. Very active (hard exercise/sports 6-7 days/week)");
        System.out.println("5. Extra active (very hard exercise/sports & physical job)");

        System.out.print("Enter your choice (1-5): ");
        int activityLevel = sc.nextInt();

        
        double bmr;
        if (gender == 'M' || gender == 'm') {
            bmr = 10 * weight + 6.25 * height - 5 * age + 5;
        } else {
            bmr = 10 * weight + 6.25 * height - 5 * age - 161;
        }

        
        double dailyCalories = bmr;
        switch (activityLevel) {
            case 1:
                dailyCalories *= 1.2;
                break;
            case 2:
                dailyCalories *= 1.375;
                break;
            case 3:
                dailyCalories *= 1.55;
                break;
            case 4:
                dailyCalories *= 1.725;
                break;
            case 5:
                dailyCalories *= 1.9;
                break;
            default:
                System.out.println("Invalid activity level selected.");
                return;
        }

    
        System.out.println("\nHello " + name + "!");
        System.out.printf("Your Basal Metabolic Rate (BMR) is: %.2f calories/day%n", bmr);
        System.out.printf("Your estimated daily calorie requirement is: %.2f calories/day%n", dailyCalories);

        sc.close();
    }
}

