import java.util.*;

class Student {
    String USN, Name, Branch;
    double CGPA;

    Student(String usn, String name, String branch, double cgpa) {
        USN = usn;
        Name = name;
        Branch = branch;
        CGPA = cgpa;
    }

    void display() {
        System.out.println(USN + " " + Name + " " + Branch + " " + CGPA);
    }
}

public class PlacementRegistration {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        Student s = new Student(usn, name, branch, cgpa);

        list.add(s);
        map.put(usn, s);

        System.out.println("\nStudent registered successfully");

        System.out.print("Enter USN to search: ");
        sc.nextLine();
        String key = sc.nextLine();

        if (map.containsKey(key)) {
            System.out.println("Student Found:");
            map.get(key).display();
        } else {
            System.out.println("Student not found");
        }

        System.out.print("\nEnter USN to remove: ");
        String del = sc.nextLine();

        if (map.containsKey(del)) {
            Student removed = map.remove(del);
            list.remove(removed);
            System.out.println("Student removed successfully");
        } else {
            System.out.println("Student not found");
        }

        System.out.println("\nRegistered Students:");

        Iterator<Student> it = list.iterator();

        while (it.hasNext()) {
            it.next().display();
        }
    }
}