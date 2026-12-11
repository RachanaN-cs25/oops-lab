
import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String USN, Name;
    Integer Marks;
    Result Status;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter Marks (-1 for absent): ");
        int m = sc.nextInt();

        Marks = m;  // Autoboxing

        int marks = Marks;  // Unboxing

        if (marks == -1)
            Status = Result.ABSENT;
        else if (marks >= 40)
            Status = Result.PASS;
        else
            Status = Result.FAIL;
    }

    void display() {
        System.out.println("\n----- Examination Result -----");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result: " + Status);
    }
}

public class OnlineExamination {
    public static void main(String[] args) {
        Student s = new Student();

        s.accept();
        s.display();
    }
}
