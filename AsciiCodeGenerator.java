import java.util.Scanner;

public class AsciiCodeGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== ASCII CODE GENERATOR =====");
            System.out.println("1. Find ASCII value of a character");
            System.out.println("2. Find character from ASCII value");
            System.out.println("3. Display all ASCII values (0–127)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a character: ");
                    char ch = sc.next().charAt(0);
                    System.out.println("ASCII value of '" + ch + "' is: " + (int) ch);
                    break;

                case 2:
                    System.out.print("Enter an ASCII value (0–127): ");
                    int ascii = sc.nextInt();
                    if (ascii >= 0 && ascii <= 127) {
                        System.out.println("Character for ASCII value " + ascii + " is: " + (char) ascii);
                    } else {
                        System.out.println("Invalid ASCII value! Please enter between 0 and 127.");
                    }
                    break;

                case 3:
                    System.out.println("ASCII values from 0 to 127:");
                    for (int i = 0; i <= 127; i++) {
                        System.out.println(i + " --> " + (char) i);
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}