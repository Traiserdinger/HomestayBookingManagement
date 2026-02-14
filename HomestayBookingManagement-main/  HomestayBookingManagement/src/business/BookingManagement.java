package business;

import java.io.*;
import java.util.ArrayList;
import model.Booking;
import model.Tour;
import tools.Acceptable;

public class BookingManagement implements IService {
    private ArrayList<Booking> bookings = new ArrayList<>();
    private TourManagement tourMgr;
    private final String BOOKING_FILE = "Bookings.txt";

    public BookingManagement(TourManagement tourMgr) {
        this.tourMgr = tourMgr;
        loadBookings();
    }

    private void loadBookings() {
        bookings.clear();
        File f = new File(BOOKING_FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    bookings.add(new Booking(parts[0].trim(), parts[1].trim(), parts[2].trim(), 
                                             parts[3].trim(), Integer.parseInt(parts[4].trim()), parts[5].trim()));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading bookings.");
        }
    }

    @Override
    public void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(BOOKING_FILE))) {
            for (Booking b : bookings) {
                pw.println(b.getBookingID() + "," + b.getFullname() + "," + b.getTourID() + "," + 
                           b.getBookingDate() + "," + b.getNumberguests() + "," + b.getPhone());
            }
            System.out.println("Bookings saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving bookings.");
        }
    }

    @Override
    public void displayAll() {
        System.out.println("----- BOOKINGS -----");
        for (Booking b : bookings) System.out.println(b);
    }

    public void addBooking() {
        String id;
        while(true) {
            id = Acceptable.checkRegex("Booking ID (Bxxxxx): ", "B\\d{5}", "Invalid format");
            if(findBooking(id) == null) break;
            System.err.println("Existed.");
        }
        String tourID;
        Tour t;
        while(true) {
            tourID = Acceptable.checkString("Tour ID: ");
            t = tourMgr.findTourByID(tourID);
            if(t != null) break;
            System.err.println("Tour not found.");
        }
        String name = Acceptable.checkString("Name: ");
        String phone = Acceptable.checkRegex("Phone: ", "0\\d{9}", "10 digits start with 0");
        String date = Acceptable.checkDate("Date");
        int guests = Acceptable.checkInt("Guests: ", 1, 100);
        
        bookings.add(new Booking(id, name, tourID, date, guests, phone));
        t.setNumberTourist(t.getNumberTourist() + guests);
        System.out.println("Success.");
        saveData();
    }

    public void removeBooking() {
        String id = Acceptable.checkString("ID to remove: ");
        Booking b = findBooking(id);
        if(b==null) { System.err.println("Not found"); return; }
        Tour t = tourMgr.findTourByID(b.getTourID());
        if(t!=null) {
            t.setNumberTourist(Math.max(0, t.getNumberTourist() - b.getNumberguests()));
        }
        bookings.remove(b);
        System.out.println("Removed.");
        saveData();
    }

    public void updateBooking() {
        String id = Acceptable.checkString("ID to update: ");
        Booking b = findBooking(id);
        if(b==null) { System.err.println("Not found"); return; }
        b.setFullname(Acceptable.checkString("New Name: "));
        b.setPhone(Acceptable.checkRegex("New Phone: ", "0\\d{9}", "Invalid phone"));
        System.out.println("Updated.");
        saveData();
    }

    public void searchBookingByName() {
        String name = Acceptable.checkString("Search Name: ").toLowerCase();
        for(Booking b : bookings) {
            if(b.getFullname().toLowerCase().contains(name)) System.out.println(b);
        }
    }

    public void displayBookings() { displayAll(); }

    private Booking findBooking(String id) {
        for(Booking b : bookings) if(b.getBookingID().equalsIgnoreCase(id)) return b;
        return null;
    }
}