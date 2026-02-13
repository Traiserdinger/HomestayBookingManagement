package model;

public class Tour {

    private String tourID;
    private String tourname;
    private String time;
    private int price;
    private String homeID;
    private String departureDate;
    private String endDate;
    private int numberTourist;
    private boolean isBooked;

    public Tour(String tourID, String tourname, String time, int price, String homeID, String departureDate, String endDate, int numberTourist, boolean isBooked) {
        this.tourID = tourID;
        this.tourname = tourname;
        this.time = time;
        this.price = price;
        this.homeID = homeID;
        this.departureDate = departureDate;
        this.endDate = endDate;
        this.numberTourist = numberTourist;
        this.isBooked = isBooked;
    }

    public String getTourID() {
        return tourID;
    }

    public void setTourID(String tourID) {
        this.tourID = tourID;
    }

    public String getTourname() {
        return tourname;
    }

    public void setTourname(String tourname) {
        this.tourname = tourname;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getHomeID() {
        return homeID;
    }

    public void setHomeID(String homeID) {
        this.homeID = homeID;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public int getNumberTourist() {
        return numberTourist;
    }

    public void setNumberTourist(int numberTourist) {
        this.numberTourist = numberTourist;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setIsBooked(boolean isBooked) {
        this.isBooked = isBooked;
    }

    @Override
    public String toString() {
        return String.format("| %-8s | %-20s | %-15s | %-8d | %-8s | %-12s | %-12s | %-5d | %-6b |", tourID, tourname,
                time, price, homeID, departureDate, endDate, numberTourist, isBooked);
    }

}
