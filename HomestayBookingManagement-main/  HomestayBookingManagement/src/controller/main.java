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
            System.out.println("\n========== SYSTEM ==========");
            System.out.println("1. Read data from a file");
            System.out.println("2. Add a new Tour");
            System.out.println("3. Update a tour by ID ");
            System.out.println("4. List Tours (< Today)");
            System.out.println("5. List Tours (> Today & Sorted)");
            System.out.println("6. Add a new Booking");
            System.out.println("7. Remove a Booking by bookingID");
            System.out.println("8. Update a Booking by bookingID");
            System.out.println("9. List all Booking");
            System.out.println("10. Statistics (Homestays)");
            System.out.println("11. Save Data");
            System.out.println("12. Quit");

            choice = Acceptable.checkInt("Choice: ", 1, 12);
            switch (choice) {
                case 1:
                    tourMgr.displayAll();
                    bookingMgr.displayAll();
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
                    tourMgr.statisticHomestay();
                    break;
                case 11:
                    tourMgr.saveData();
                    bookingMgr.saveData();
                    System.out.println("Data saved manually.");
                    break;
                case 12:
                    tourMgr.saveData();
                    bookingMgr.saveData();
                    System.out.println("Data saved. Exit!");
                    break;
            }
        } while (choice != 12);
    }
}
