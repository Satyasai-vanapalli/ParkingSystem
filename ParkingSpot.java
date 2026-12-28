class ParkingSpot {
    int spotNumber;
    boolean isEmpty = true;
    String vehicleNumber;

    void park(String number) {
        vehicleNumber = number;
        isEmpty = false;
    }

    void remove() {
        isEmpty = true;
        vehicleNumber = null;
    }
  
}