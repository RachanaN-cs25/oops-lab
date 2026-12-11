import java.util.*;

public class BusRoute {
    public static void main(String[] args) {

        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        route.add("Majestic");
        route.add("Vijayanagar");
        route.add("Kengeri");

        System.out.println("Initial Bus Route: " + route);

        // Add at beginning
        System.out.print("Enter stop to add at beginning: ");
        String first = sc.nextLine();
        route.addFirst(first);
        System.out.println("Bus stop added successfully");

        // Add at end
        System.out.print("Enter stop to add at end: ");
        String last = sc.nextLine();
        route.addLast(last);
        System.out.println("Bus stop added successfully");

        // Add at specified position
        System.out.print("Enter new bus stop: ");
        String stop = sc.nextLine();

        System.out.print("Enter position: ");
        int pos = sc.nextInt();

        if (pos >= 1 && pos <= route.size() + 1) {
            route.add(pos - 1, stop);
            System.out.println("Bus stop added successfully");
        } else {
            System.out.println("Invalid position");
        }

        sc.nextLine();

        // Search a bus stop
        System.out.print("Enter stop to search: ");
        String search = sc.nextLine();

        if (route.contains(search))
            System.out.println("Bus stop found");
        else
            System.out.println("Bus stop not found");

        // Remove by name
        System.out.print("Enter stop name to remove: ");
        String remove = sc.nextLine();

        if (route.remove(remove))
            System.out.println("Bus stop removed successfully");
        else
            System.out.println("Bus stop not found");

        // Remove by position
        System.out.print("Enter position to remove: ");
        int rpos = sc.nextInt();

        if (rpos >= 1 && rpos <= route.size()) {
            route.remove(rpos - 1);
            System.out.println("Bus stop removed successfully");
        } else {
            System.out.println("Invalid position");
        }

        // Display final route
        System.out.println("Final Bus Route: " + route);

        sc.close();
    }
}
