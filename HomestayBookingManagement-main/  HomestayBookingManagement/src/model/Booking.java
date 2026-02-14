package model;
import java.io.Serializable;

public class Booking implements Serializable {
    private String bookingID;
    private String fullname;
    private String tourID;
    private String bookingDate;
    private int numberguests;
    private String phone;

    public Booking(String bookingID, String fullname, String tourID, String bookingDate, int numberguests, String phome) {
        this.bookingID = bookingID;
        this.fullname = fullname;
        this.tourID = tourID;
        this.bookingDate = bookingDate;
        this.numberguests = numberguests;
        this.phone = phone;
    }

    public String getBookingID() {
        return bookingID; 
    }
    public void setBookingID(String bookingID) { 
        this.bookingID = bookingID;
    }

    public String getFullname() { 
        return fullname; 
    }
    public void setFullname(String fullname) { 
        this.fullname = fullname; 
    }

    public String getTourID() { 
        return tourID; 
    }
    public void setTourID(String tourID) { 
        this.tourID = tourID; 
    }

    public String getBookingDate() { 
        return bookingDate; 
    }
    public void setBookingDate(String bookingDate) { 
        this.bookingDate = bookingDate; 
    }

    
    public int getNumberguests() {
        return numberguests; 
    }
  
    public void setNumberguests(int numberguests) {
        this.numberguests = numberguests;
    }

    public String getPhone() { 
        return phone; 
    }
    public void setPhone(String phone) { 
        this.phone = phone; 
    }

    @Override
    public String toString() {
       
        return String.format("| %-8s | %-20s | %-8s | %-12s | %-5d | %-12s |", bookingID, fullname, tourID, bookingDate, numberguests, phone);
    }
}
