import java.util.Scanner;
class InvalidSeatException extends Exception {
    InvalidSeatException(String message) { super(message); }
}
public class RailwayDemo {
    static void reserve(int seat) throws InvalidSeatException {
        if (seat < 1 || seat > 100) throw new InvalidSeatException("Seat number must be between 1 and 100.");
        System.out.println("Seat " + seat + " reserved successfully.");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
            System.out.print("Enter seat number (1-100): ");
            int seat=Integer.parseInt(sc.nextLine());
            reserve(seat);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: enter a numeric seat number.");
        } catch (InvalidSeatException e) {
            System.out.println("Reservation failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            System.out.println("Reservation process completed."); sc.close();
        }
    }
}
