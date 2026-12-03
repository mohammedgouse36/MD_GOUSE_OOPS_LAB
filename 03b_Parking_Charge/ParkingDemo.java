interface ParkingCharge { double calculateCharge(int hours); }
class TwoWheeler implements ParkingCharge { public double calculateCharge(int hours) { return hours * 10.0; } }
class FourWheeler implements ParkingCharge { public double calculateCharge(int hours) { return hours * 20.0; } }
public class ParkingDemo {
    public static void main(String[] args) {
        ParkingCharge vehicle; int hours=3;
        vehicle=new TwoWheeler(); System.out.println("Two Wheeler charge for " + hours + " hours: Rs." + vehicle.calculateCharge(hours));
        vehicle=new FourWheeler(); System.out.println("Four Wheeler charge for " + hours + " hours: Rs." + vehicle.calculateCharge(hours));
    }
}
