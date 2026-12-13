import java.util.LinkedList;
import java.util.Scanner;
public class BusRouteManagement {
    public static void main(String[] args) {
        LinkedList<String> busStops = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice, position;
        String stop;
        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Bus Stop at Beginning");
            System.out.println("2. Add Bus Stop at End");
            System.out.println("3. Add Bus Stop at Specific Position");
            System.out.println("4. Remove Bus Stop by Name");
            System.out.println("5. Remove Bus Stop by Position");
            System.out.println("6. Search Bus Stop");
            System.out.println("7. Display All Bus Stops");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    busStops.addFirst(stop);
                    System.out.println("Bus stop added successfully at beginning.");
                    break;
                case 2:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    busStops.addLast(stop);
                    System.out.println("Bus stop added successfully at end.");
                    break;
                case 3:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();
                    System.out.print("Enter position: ");
                    position = sc.nextInt();
                    if (position >= 1 && position <= busStops.size() + 1) {
                        busStops.add(position - 1, stop);
                        System.out.println("Bus stop added successfully.");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;
                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    stop = sc.nextLine();
                    if (busStops.remove(stop)) {
                        System.out.println("Bus stop deleted successfully.");
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;
                case 5:
                    System.out.print("Enter position to remove: ");
                    position = sc.nextInt();
                    if (position >= 1 && position <= busStops.size()) {
                        stop = busStops.remove(position - 1);
                        System.out.println(stop + " deleted successfully.");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;
                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    stop = sc.nextLine();

                    if (busStops.contains(stop)) {
                        System.out.println("Bus stop found: " + stop);
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;
                case 7:
                    System.out.println("\nComplete Bus Route:");
                    if (busStops.isEmpty()) {
                        System.out.println("No bus stops available.");
                    } else {
                        for (int i = 0; i < busStops.size(); i++) {
                            System.out.println((i + 1) + ". " + busStops.get(i));
                        }
                    }
                    break;
                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 8);
        sc.close();
    }
}
