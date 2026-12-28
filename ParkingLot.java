import java.util.ArrayList;

class ParkingLot {
    ArrayList<ParkingSpot> spots = new ArrayList<>();
    double totalEarnings = 0;

    ParkingLot(int totalSpots) {
        for (int i = 1; i <= totalSpots; i++) {
            ParkingSpot spot = new ParkingSpot();
            spot.spotNumber = i;
            spots.add(spot);
        }
    }



    Ticket parkVehicle(String vehicleNumber, String vehicleType) {
        for (ParkingSpot spot : spots) {
            if (spot.isEmpty) {
                spot.park(vehicleNumber);
                Ticket t = new Ticket();
                t.vehicleNumber = vehicleNumber;
                t.vehicleType = vehicleType;
                t.spotNumber = spot.spotNumber;
                t.entryTime = System.currentTimeMillis();
                return t;
            }
        }
        return null;
    }

    double leaveVehicle(Ticket ticket) {
        long exitTime = System.currentTimeMillis();
        long parkedTime = exitTime - ticket.entryTime;
        double hoursDouble = parkedTime / (1000.0 * 60 * 60);
        long hours = (long) Math.ceil(hoursDouble);
        if (hours == 0) hours = 1;
        double money;
        if (ticket.vehicleType.equalsIgnoreCase("bike")) {
            money = hours * 30;
        } else {
            money = hours * 50;
        }

        for (ParkingSpot spot : spots) {
            if (spot.spotNumber == ticket.spotNumber) {
                spot.remove();
                break;
            }
        }
        totalEarnings = totalEarnings + money;
        return money;
    }

    void showSpots() {
        for (ParkingSpot spot : spots) {
            if (spot.isEmpty) {
                System.out.println("Spot " + spot.spotNumber + ": Empty");
            } else {
                System.out.println("Spot " + spot.spotNumber + ": " + spot.vehicleNumber);
            }
        }
    }  
}