import java.util.Scanner;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(5);
        HashMap<String, Ticket> tickets = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Leave Vehicle");
            System.out.println("3. Show Spots");
            System.out.println("4. Show Total Earnings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 4) {
                System.out.println("Bye");
                break;
            }

            if (choice == 1) {
                System.out.print("Enter vehicle number: ");
                String vehicleNumber = sc.next();

                if (tickets.containsKey(vehicleNumber)) {
                    System.out.println("Vehicle already parked");
                } else {
                    System.out.print("Enter vehicle type (car/bike): ");
                    String vehicleType = sc.next();
                    Ticket t = lot.parkVehicle(vehicleNumber, vehicleType);

                    if (t == null) {
                        System.out.println("Parking Full");
                    } else {
                        tickets.put(vehicleNumber, t);
                        System.out.println("Parked at spot: " + t.spotNumber);
                    }
                }
            }else if (choice == 2) {
                System.out.print("Enter vehicle number: ");
                String vehicleNumber = sc.next();

                Ticket t = tickets.get(vehicleNumber);

                if (t == null) {
                    System.out.println("Vehicle not found");
                } else {
                    double money = lot.leaveVehicle(t);
                    tickets.remove(vehicleNumber);
                    System.out.println("Vehicle left. Pay Rs." + money);
                }
            }else if (choice == 3) {
                lot.showSpots();
            }else if (choice == 4) {
                System.out.println("Total Earnings: Rs." + lot.totalEarnings);
            }else if(choice == 5) {
                System.out.println("Bye");
                break;
            }else {
                System.out.println("Invalid choice");
            }
        }
    }
}