class BusReservation {
    private boolean seatAvailable = true;
    private boolean synchronizedBooking;
    BusReservation(boolean synchronizedBooking) {
        this.synchronizedBooking = synchronizedBooking;
    }
    public void bookSeat(String customerName) {
        if (synchronizedBooking) {
            bookSeatSynchronized(customerName);
        } else {
            bookSeatWithoutSynchronization(customerName);
        }
    }
    public void bookSeatWithoutSynchronization(String customerName) {
        System.out.println(customerName + " is checking the seat...");
        if (seatAvailable) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            seatAvailable = false;
            System.out.println(customerName +
                    " successfully booked the seat!");
        } else {
            System.out.println(customerName +
                    " failed! Seat is already booked.");
        }
    }
    public synchronized void bookSeatSynchronized(String customerName) {
        System.out.println(customerName + " is checking the seat...");
        if (seatAvailable) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            seatAvailable = false;
            System.out.println(customerName +
                    " successfully booked the seat!");
        } else {
            System.out.println(customerName +
                    " failed! Seat is already booked.");
        }
    }
}
public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("WITHOUT SYNCHRONIZATION");
        BusReservation bus1 = new BusReservation(false);
        Thread t1 = new Thread(() ->
                bus1.bookSeat("Customer 1"));
        Thread t2 = new Thread(() ->
                bus1.bookSeat("Customer 2"));
        Thread t3 = new Thread(() ->
                bus1.bookSeat("Customer 3"));
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("\nWITH SYNCHRONIZATION");
        BusReservation bus2 = new BusReservation(true);
        Thread t4 = new Thread(() ->
                bus2.bookSeat("Customer 1"));
        Thread t5 = new Thread(() ->
                bus2.bookSeat("Customer 2"));
        Thread t6 = new Thread(() ->
                bus2.bookSeat("Customer 3"));
        t4.start();
        t5.start();
        t6.start();
        t4.join();
        t5.join();
        t6.join();
    }
}
