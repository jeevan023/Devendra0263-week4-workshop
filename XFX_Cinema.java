import java.util.Scanner;

public class XFX_Cinema {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("\t\tXFX Cinema");
        System.out.println(" Welcome to XFX Cinema!");

        System.out.print("Please enter your age: ");
        int age = s.nextInt();
        s.nextLine(); 

        int basePrice;
        if (age < 18) {
            basePrice = 150;
            System.out.println("The base price for children is Rs. " + basePrice);
        } else if (age < 60) {
            basePrice = 250;
            System.out.println("The base price for adult is Rs. " + basePrice);
        } else {
            basePrice = 200;
            System.out.println("The base price for senior citizens is Rs. " + basePrice);
        }

        System.out.print("Enter the language of your movie (Hindi or English): ");
        String language = s.nextLine();

        double priceAfterLanguage = basePrice;
        if (language.equalsIgnoreCase("hindi")) {
            priceAfterLanguage += 50;
        } else if (language.equalsIgnoreCase("english")) {
            priceAfterLanguage += 100;
        }
        System.out.println("The new price of your movie is Rs. " + priceAfterLanguage);

        // Apply discounts
        double finalPrice = priceAfterLanguage;

        System.out.print("Is it a festive day? (yes or no): ");
        String festive = s.nextLine();
        if (festive.equalsIgnoreCase("yes")) {
            finalPrice = finalPrice * (1 - 0.15);  
            System.out.printf("After festive-day discount, price is Rs. %.2f%n", finalPrice);
        }

        System.out.print("Are you a student? (yes or no): ");
        String student = s.nextLine();
        if (student.equalsIgnoreCase("yes")) {
            finalPrice = finalPrice * (1 - 0.20); 
        }

        System.out.printf("The discounted price is Rs. %.2f%n", finalPrice);

        s.close();
    }
}
