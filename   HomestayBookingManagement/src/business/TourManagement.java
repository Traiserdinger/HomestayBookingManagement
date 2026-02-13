package business;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import model.Homestay;
import model.Tour;
import tools.Acceptable;

public class TourManagement {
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
            System.out.println("Loading Homestays from: " + f.getAbsolutePath());
            if (!f.exists()) {
                System.err.println("Warning: File " + HOMESTAY_FILE + " not found! Please check file path.");
                return;
            }
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.replace("\uFEFF", "").trim();
                    if (line.isEmpty()) continue;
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
                        System.err.println("Error parsing homestay line: " + line + " -> " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading homestay file: " + e.getMessage());
            }
        }
        public void loadTours() {
            tours.clear();
            File f = new File(TOUR_FILE);

            System.out.println("Loading Tours from: " + f.getAbsolutePath());

            if (!f.exists()) {
                System.err.println("Warning: File " + TOUR_FILE + " not found!");
                return;
            }
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.replace("\uFEFF", "").trim();
                    if (line.isEmpty()) continue;
                    String[] parts = line.split(",");
                    try {
                        if (parts.length >= 9) {
                            String id = parts[0].trim();
                            String title = parts[1].trim();
                            String time = parts[2].trim();
                            double priceDb = Double.parseDouble(parts[3].trim());
                            int price = (int) priceDb;
                            String homeID = parts[4].trim();
                            String departDate = parts[5].trim();
                            String endDate = parts[6].trim();
                            int slots = Integer.parseInt(parts[7].trim());
                            boolean isBooked = Boolean.parseBoolean(parts[8].trim());
                            tours.add(new Tour(id, title, time, price, homeID, departDate, endDate, slots, isBooked));
                        }
                    } catch (Exception e) {
                        System.err.println("Error parsing tour line: " + line + " -> " + e.getMessage());
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading tour file: " + e.getMessage());
            }
        }
    public void saveTours() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TOUR_FILE))) {
            for (Tour t : tours) {
                pw.println(t.getTourID() + "," + t.getTourname() + "," + t.getTime() + ","
                        + t.getPrice() + "," + t.getHomeID() + "," + t.getDepartureDate() + ","
                        + t.getEndDate() + "," + t.getNumberTourist() + "," + t.isBooked());
            }
            System.out.println("Saved tours successfully.");
        } catch (IOException e) {
            System.out.println("Error saving tours: " + e.getMessage());
        }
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

    public Tour findTourByID(String tourID) {
        for (Tour t : tours) {
            if (t.getTourID().equalsIgnoreCase(tourID)) {
                return t;
            }
        }
        return null;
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
        saveTours();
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

        System.out.println("--- Updating Tour: " + t.getTourname() + " ---");
        t.setTourname(Acceptable.checkString("Enter new name: "));
        t.setPrice(Acceptable.checkInt("Enter new price: ", 1, Integer.MAX_VALUE));
        t.setTime(Acceptable.checkString("Enter new time: "));
        saveTours();
        System.out.println("Update successful and saved to file.");
    }

    public void listToursByDate() {
        Date now = new Date();
        System.out.println("----- TOURS BEFORE TODAY -----");
        for (Tour t : tours) {
            Date dep = Acceptable.parseDate(t.getDepartureDate());
            if (dep != null && dep.before(now)) {
                System.out.println(t);
            }
        }
    }

    public void sortTours() {
        Date now = new Date();
        ArrayList<Tour> futureTours = new ArrayList<>();
        for (Tour t : tours) {
            Date dep = Acceptable.parseDate(t.getDepartureDate());
            if (dep != null && dep.after(now)) {
                futureTours.add(t);
            }
        }

        futureTours.sort((t1, t2) -> Integer.compare(t2.getPrice(), t1.getPrice()));

        System.out.println("----- FUTURE TOURS (SORTED BY PRICE) -----");
        for (Tour t : futureTours) {
            System.out.println(t);
        }
    }
}
