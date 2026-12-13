import java.util.*;
class Student {
    String USN, Name, Branch;
    double CGPA;
    Student(String USN, String Name, String Branch, double CGPA) {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }
    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println("--------------------------");
    }
}
public class CollegePlacement {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== COLLEGE PLACEMENT REGISTRATION SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. Search Student by USN");
            System.out.println("3. Remove Student Record");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();
                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student already registered!");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();
                    Student s = new Student(usn, name, branch, cgpa);
                    studentList.add(s);
                    studentMap.put(usn, s);
                    System.out.println("Student registered successfully!");
                    break;
                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();
                    if (studentMap.containsKey(usn)) {
                        System.out.println("\nStudent Found:");
                        studentMap.get(usn).display();
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;
                case 3:
                    System.out.print("Enter USN to remove: ");
                    usn = sc.nextLine();
                    if (studentMap.containsKey(usn)) {
                        Student removed = studentMap.remove(usn);
                        studentList.remove(removed);

                        System.out.println("Student record removed successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;
                case 4:
                    System.out.println("\n===== REGISTERED STUDENTS =====");
                    if (studentList.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        Iterator<Student> itr = studentList.iterator();
                        while (itr.hasNext()) {
                            Student student = itr.next();
                            student.display();
                        }
                    }
                    break;
                case 5:
                    System.out.println("Exiting College Placement System.");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
        sc.close();
    }
}
