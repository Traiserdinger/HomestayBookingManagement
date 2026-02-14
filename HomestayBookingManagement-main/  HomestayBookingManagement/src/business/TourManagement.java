package business;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import model.Homestay;
import model.Tour;
import tools.Acceptable;

public class TourManagement implements IService {

    private ArrayList<Homestay> homestays = new ArrayList<>();
    private ArrayList<Tour> tours = new ArrayList<>();
    private final String HOMESTAY_FILE = "Homestays.txt";
    private final String TOUR_FILE = "Tours.txt";

    public TourManagement() {
        loadHomestays();
        loadTours();
    }

    public void loadHomestays() {
        homestays.clear();
        File f = new File(HOMESTAY_FILE);
        if (!f.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.replace("\uFEFF", "").trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("-");
                try {
                    if (parts.length >= 5) {
                        String id = parts[0].trim();
                        String name = parts[1].trim();
                        int roomNum = Integer.parseInt(parts[2].trim());
                        StringBuilder address = new StringBuilder();
                        for (int i = 3; i < parts.length - 1; i++) {
                            address.append(parts[i]).append("-");
                        }
                        String finalAddress = address.toString();
                        if (finalAddress.endsWith("-")) {
                            finalAddress = finalAddress.substring(0, finalAddress.length() - 1);
                        }
                        int capacity = Integer.parseInt(parts[parts.length - 1].trim());
                        homestays.add(new Homestay(id, name, roomNum, finalAddress, capacity));
                    }
                } catch (Exception e) {
                    // Skip error line
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading homestay file.");
        }
    }

    public void loadTours() {
        tours.clear();
        File f = new File(TOUR_FILE);
        if (!f.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.replace("\uFEFF", "").trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                try {
                    if (parts.length >= 9) {
                        double priceDb = Double.parseDouble(parts[3].trim());
                        tours.add(new Tour(parts[0].trim(), parts[1].trim(), parts[2].trim(), (int) priceDb,
                                parts[4].trim(), parts[5].trim(), parts[6].trim(),
                                Integer.parseInt(parts[7].trim()), Boolean.parseBoolean(parts[8].trim())));
                    }
                } catch (Exception e) {
                    // Skip error line
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading tour file.");
        }
    }

    @Override
    public void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TOUR_FILE))) {
            for (Tour t : tours) {
                pw.println(t.getTourID() + "," + t.getTourname() + "," + t.getTime() + ","
                        + t.getPrice() + "," + t.getHomeID() + "," + t.getDepartureDate() + ","
                        + t.getEndDate() + "," + t.getNumberTourist() + "," + t.isBooked());
            }
            System.out.println("Tours saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving tours.");
        }
    }

    @Override
    public void displayAll() {
        System.out.println("----- HOMESTAYS -----");
        for (Homestay h : homestays) {
            System.out.println(h);
        }
        System.out.println("\n----- TOURS -----");
        for (Tour t : tours) {
            System.out.println(t);
        }
    }

    public Tour findTourByID(String id) {
        for (Tour t : tours) {
            if (t.getTourID().equalsIgnoreCase(id)) {
                return t;
            }
        }
        return null;
    }

    public Homestay findHomestayByID(String id) {
        for (Homestay h : homestays) {
            if (h.getHomeId().equalsIgnoreCase(id)) {
                return h;
            }
        }
        return null;
    }

    public boolean isHomestayExist(String homeID) {
        for (Homestay h : homestays) {
            if (h.getHomeId().equalsIgnoreCase(homeID)) {
                return true;
            }
        }
        return false;
    }

    public int getHomestayCapacity(String homeID) {
        for (Homestay h : homestays) {
            if (h.getHomeId().equalsIgnoreCase(homeID)) {
                return h.getMaxCapacity();
            }
        }
        return 0;
    }

    public boolean checkDateOverlap(String homeID, Date start, Date end) {
        for (Tour t : tours) {
            if (t.getHomeID().equalsIgnoreCase(homeID)) {
                Date tStart = Acceptable.parseDate(t.getDepartureDate());
                Date tEnd = Acceptable.parseDate(t.getEndDate());
                if (tStart != null && tEnd != null) {
                    if (!(end.before(tStart) || start.after(tEnd))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void addTour() {
        String tourID = "";
        int count = 0;
        while (true) {
            tourID = Acceptable.checkString("Enter Tour ID: ");
            if (findTourByID(tourID) == null) {
                break;
            }
            System.err.println("Tour ID already exists!");
            count++;
            if (count >= 3) {
                System.err.println("You have entered duplicate ID 3 times. Returning to menu...");
                return;
            }
        }
        String tourName = Acceptable.checkString("Enter Tour Name: ");
        String time = Acceptable.checkString("Enter Time (e.g., 2 days 1 night): ");
        int price = Acceptable.checkInt("Enter Price: ", 1, Integer.MAX_VALUE);

        String homeID = "";
        count = 0;
        while (true) {
            homeID = Acceptable.checkRegex("Enter Homestay ID (HSxxxx): ", "HS\\d{4,5}", "Invalid format!");
            if (isHomestayExist(homeID)) {
                break;
            }
            System.err.println("Homestay ID does not exist!");
            count++;

            if (count >= 3) {
                System.err.println("You have entered wrong Homestay ID 3 times. Returning to menu...");
                return;
            }
        }
        String depDate, endDate;
        while (true) {
            depDate = Acceptable.checkDate("Enter Departure Date");
            endDate = Acceptable.checkDate("Enter End Date");
            Date d1 = Acceptable.parseDate(depDate);
            Date d2 = Acceptable.parseDate(endDate);

            if (d1 != null && d2 != null && d1.before(d2)) {
                if (!checkDateOverlap(homeID, d1, d2)) {
                    break;
                } else {
                    System.err.println("This Homestay is busy during this period!");
                }
            } else {
                System.err.println("End Date must be after Departure Date!");
            }
        }
        tours.add(new Tour(tourID, tourName, time, price, homeID, depDate, endDate, 0, false));
        System.out.println("Added new tour successfully.");
        saveData();
    }

    public void updateTour() {
        String tourID = "";
        int count = 0;
        Tour t = null;
        while (true) {
            tourID = Acceptable.checkString("Enter Tour ID to update: ");
            t = findTourByID(tourID);
            if (t != null) {
                break;
            }
            System.err.println("Tour ID does not exist!");
            count++;
            if (count >= 3) {
                System.err.println("You have entered wrong ID 3 times. Returning to menu...");
                return;
            }
        }
    }

    public void listToursByDate() {
        Date now = new Date();
        for (Tour t : tours) {
            Date d = Acceptable.parseDate(t.getDepartureDate());
            if (d != null && d.before(now)) {
                System.out.println(t);
            }
        }
    }

    public void sortTours() {
        ArrayList<Tour> list = new ArrayList<>();
        Date now = new Date();
        for (Tour t : tours) {
            Date d = Acceptable.parseDate(t.getDepartureDate());
            if (d != null && d.after(now)) {
                list.add(t);
            }
        }
        list.sort((o1, o2) -> Integer.compare(o1.getPrice(), o2.getPrice()));
        for (Tour t : list) {
            System.out.println(t);
        }
    }

    public void statisticHomestay() {
        System.out.println("----- HOMESTAY STATISTICS -----");
        System.out.printf("%-20s | %-15s\n", "Homestay Name", "Total Tourists");
        for (Homestay h : homestays) {
            int count = 0;
            for (Tour t : tours) {
                if (t.getHomeID().equalsIgnoreCase(h.getHomeId())) {
                    count += t.getNumberTourist();
                }
            }
            System.out.printf("%-20s | %-15d\n", h.getHomeName(), count);
        }
    }
}
