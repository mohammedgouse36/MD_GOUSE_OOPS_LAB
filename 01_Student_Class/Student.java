import java.util.Scanner;

class Student {
    String usn, name;
    void accept(Scanner sc) {
        System.out.print("Enter USN: "); usn = sc.nextLine();
        System.out.print("Enter Name: "); name = sc.nextLine();
    }
    void display() { System.out.println("USN: " + usn + ", Name: " + name); }
}

class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student(); Student s2 = new Student();
        System.out.println("Enter details of Student 1:"); s1.accept(sc);
        System.out.println("Enter details of Student 2:"); s2.accept(sc);
        System.out.println("\nStudent Details:"); s1.display(); s2.display();
        sc.close();
    }
}
