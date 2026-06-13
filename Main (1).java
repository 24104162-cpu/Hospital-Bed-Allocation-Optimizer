import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total number of beds: ");
        int totalBeds = sc.nextInt();

        int[] beds = new int[totalBeds]; // 0 = empty, else patient ID

        while (true) {
            System.out.println("\n--- Hospital Bed System ---");
            System.out.println("1. Admit Patient");
            System.out.println("2. View Beds");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter patient ID: ");
                int patient = sc.nextInt();

                boolean allocated = false;

                for (int i = 0; i < totalBeds; i++) {
                    if (beds[i] == 0) {
                        beds[i] = patient;
                        System.out.println("Patient " + patient + " assigned to Bed " + (i + 1));
                        allocated = true;
                        break;
                    }
                }

                if (!allocated) {
                    System.out.println("No beds available! Patient must wait.");
                }

            } 
            else if (choice == 2) {
                System.out.println("\n--- Bed Status ---");
                for (int i = 0; i < totalBeds; i++) {
                    if (beds[i] == 0) {
                        System.out.println("Bed " + (i + 1) + ": Empty");
                    } else {
                        System.out.println("Bed " + (i + 1) + ": Patient " + beds[i]);
                    }
                }
            } 
            else if (choice == 3) {
                System.out.println("Exiting system...");
                break;
            } 
            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}