package controller;

import business.BookingManagement;
import business.TourManagement;
import tools.Acceptable;

public class main {

    public static void main(String[] args) {
        TourManagement tourMgr = new TourManagement();
        BookingManagement bookingMgr = new BookingManagement(tourMgr);
        int choice;

        do {
            System.out.println("\n========== TOUR MANAGEMENT SYSTEM ==========");
            System.out.println("1. Read and Display Data");
            System.out.println("2. Add new Tour");
            System.out.println("3. Update Tour");
            System.out.println("4. List Tours (Departure < Today)");
            System.out.println("5. List Tours (Departure > Today & Sort)");
            System.out.println("6. Add new Booking");
            System.out.println("7. Remove Booking");
            System.out.println("8. Update Booking");
            System.out.println("9. List Booking by Name");
            System.out.println("10. Display All Bookings");
            System.out.println("11. Quit");

            choice = Acceptable.checkInt("Enter your choice: ", 1, 11);

            switch (choice) {
                case 1:
                    tourMgr.displayAll();
                    break;
                case 2:
                    tourMgr.addTour();
                    break;
                case 3:
                    tourMgr.updateTour();
                    break;
                case 4:
                    tourMgr.listToursByDate();
                    break;
                case 5:
                    tourMgr.sortTours();
                    break;
                case 6:
                    bookingMgr.addBooking();
                    break;
                case 7:
                    bookingMgr.removeBooking();
                    break;
                case 8:
                    bookingMgr.updateBooking();
                    break;
                case 9:
                    bookingMgr.searchBookingByName();
                    break;
                case 10:
                    bookingMgr.displayBookings();
                    break;
                case 11:
                    tourMgr.saveTours();
                    System.out.println("Exiting program...");
                    break;
            }
        } while (choice != 11);
    }
}
