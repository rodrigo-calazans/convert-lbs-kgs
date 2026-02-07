import java.util.Scanner;

//void main(){

public class Main{
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        // Weight Conversion Program

        // Declare Variables

        double weight;
        double newWeight;
        int choice;

        // Welcome Message

        System.out.println("Weight Conversion Program");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Convert kgs to lbs");

        // Prompt for user choice

        System.out.print("Choose an option: ");
        choice = scanner.nextInt();

        // Option 1: Convert lbs to kgs

        if (choice == 1){
            System.out.println("Nice, you want to convert LBS to KGS");
            System.out.print("Enter the weight: ");
            weight = scanner.nextDouble();
            newWeight = weight / 2.20462;
            System.out.printf("%.2f in KGS is %.2f", weight, newWeight);

            // Option 2: Convert kgs to lbs

        } else if (choice == 2) {
            System.out.println("Nice, you want to convert KGS to LBS");
            System.out.print("Enter the weight: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.printf("%.2f in LBS is %.2f", weight, newWeight);
        }

        // Option 3: Else print not a valid choice

        else{
            System.out.println("Please, choose a valid option!");
        }

        scanner.close();

    }
}
