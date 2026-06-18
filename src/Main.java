import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int option;

        Building building = new Building();

        do {
            System.out.println("Welcome to Smart City Management System");
            System.out.println("1. Add New Building");
            System.out.println("2. View All Buildings");
            System.out.println("3. Exit");
            System.out.print("Please select an option: ");
            option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1:
                    String name, address;
                    int floors;

                    System.out.print("Enter Building Name: ");
                    name = input.nextLine();
                    System.out.print("Enter Building Address: ");
                    address = input.nextLine();
                    System.out.print("Enter Number of Floors: ");
                    floors = input.nextInt();
                    input.nextLine();

                    building.addBuilding(name, address, floors);
                    System.out.println("Building added successfully!");
                    break;

                case 2:
                    if (building.name == null) {
                        System.out.println("No data yet!");
                    } else {
                        building.showBuilding();
                    }
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }

            System.out.println();

        } while (option != 3);

        input.close();
    }
}