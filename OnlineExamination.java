import java.util.Scanner;
enum Result {
    PASS, FAIL, ABSENT
}
class Student {
    int USN;
    String Name;
    Integer Marks;  
    Result Status;
    Student(int USN, String Name, Integer Marks) {
        this.USN = USN;
        this.Name = Name;
        this.Marks = Marks;  
        if (Marks == -1) {
            Status = Result.ABSENT;
        } else if (Marks >= 40) {
            Status = Result.PASS;
        } else {
            Status = Result.FAIL;
        }
    }
    void display() {
        int m = Marks;  
        System.out.println("\n----- Examination Result -----");
        System.out.println("USN          : " + USN);
        System.out.println("Name         : " + Name);
        System.out.println("Marks        : " + m);
        System.out.println("Result Status: " + Status);
    }
}
public class OnlineExamination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN: ");
        int usn = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks (-1 for Absent): ");
        int marks = sc.nextInt();
        Integer m = marks;
        Student s = new Student(usn, name, m);
        s.display();
        sc.close();
    }
}
