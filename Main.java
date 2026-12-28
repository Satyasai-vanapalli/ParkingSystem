public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(5);
        Ticket t = lot.parkVehicle("AP39AB1234");
        System.out.println("Parked at spot: " + t.spotNumber);
        double money = lot.leaveVehicle(t);
        System.out.println("Pay money: " + money);
    }
}