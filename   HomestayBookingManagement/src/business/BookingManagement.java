package business;

import java.util.ArrayList;
import java.util.Date;
import model.Booking;
import model.Tour;
import tools.Acceptable;

public class BookingManagement {

    private ArrayList<Booking> bookings = new ArrayList<>();
    private TourManagement tourMgr;

    public BookingManagement(TourManagement tourMgr) {
        this.tourMgr = tourMgr;
    }

    public void addBooking() {
        String bookingID;
        while (true) {
            bookingID = Acceptable.checkRegex("Enter Booking ID (Bxxxxx): ", "B\\d{5}", "Invalid format!");
            if (findBookingByID(bookingID) == null) {
                break;
            }
            System.err.println("Booking ID already exists!");
        }

        String tourID;
        Tour t;
        while (true) {
            tourID = Acceptable.checkString("Enter Tour ID: ");
            t = tourMgr.findTourByID(tourID);
            if (t != null) {
                break;
            }
            System.err.println("Tour ID does not exist!");
        }

        String fullName = Acceptable.checkString("Enter Guest Name: ");
        String phone = Acceptable.checkRegex("Enter Phone (10 digits): ", "\\d{10}", "Must be 10 digits");

        String bookingDate;
        while (true) {
            bookingDate = Acceptable.checkDate("Enter Booking Date");
            Date bDate = Acceptable.parseDate(bookingDate);
            Date depDate = Acceptable.parseDate(t.getDepartureDate());
            if (bDate != null && depDate != null && bDate.before(depDate)) {
                break;
            }
            System.err.println("Booking Date must be before Departure Date!");
        }

        int maxCap = tourMgr.getHomestayCapacity(t.getHomeID());
        int available = maxCap - t.getNumberTourist();
        System.out.println("Available slots: " + available);

        if (available <= 0) {
            System.err.println("Tour is full!");
            return;
        }
        int guests = Acceptable.checkInt("Enter number of guests: ", 1, available);

        bookings.add(new Booking(bookingID, fullName, tourID, bookingDate, guests, phone));

        t.setNumberTourist(t.getNumberTourist() + guests);
        t.setIsBooked(true);
        System.out.println("Booking successful!");
    }

    public void removeBooking() {

        String id = Acceptable.checkString("Enter Booking ID to remove: ");
        Booking b = findBookingByID(id);
        if (b == null) {
            System.err.println("Booking does not exist!");
            return;
        }

        Tour t = tourMgr.findTourByID(b.getTourID());
        if (t != null) {
            t.setNumberTourist(t.getNumberTourist() - b.getNumberguests());
            if (t.getNumberTourist() == 0) {
                t.setIsBooked(false);
            }
        }

        bookings.remove(b);
        System.out.println("Booking removed.");
    }

    public void updateBooking() {
        String id = Acceptable.checkString("Enter Booking ID to update: ");
        Booking b = findBookingByID(id);
        if (b == null) {
            System.err.println("Booking does not exist!");
            return;
        }
        System.out.println("Updating Booking: " + b.getBookingID());

        b.setFullname(Acceptable.checkString("Enter new name: "));
        b.setPhone(Acceptable.checkRegex("Enter new phone: ", "\\d{10}", "Must be 10 digits"));
        System.out.println("Update successful.");
    }

    public void searchBookingByName() {

        String name = Acceptable.checkString("Enter name to search: ").toLowerCase();
        System.out.println("----- SEARCH RESULTS -----");
        for (Booking b : bookings) {
            if (b.getFullname().toLowerCase().contains(name)) {
                System.out.println(b);
            }
        }
    }

    public void displayBookings() {
        System.out.println("----- BOOKING LIST -----");
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

    private Booking findBookingByID(String id) {
        for (Booking b : bookings) {
            if (b.getBookingID().equalsIgnoreCase(id)) {
                return b;
            }
        }
        return null;
    }
}
