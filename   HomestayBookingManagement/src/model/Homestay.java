package model;
import java.io.Serializable;

public class Homestay implements Serializable {
    private String homeId;
    private String homeName;
    private int roomNumber;
    private String address;
    private int maxCapacity; 

    public Homestay(String homeId, String homeName, int roomNumber, String address, int maxCapacity) {
        this.homeId = homeId;
        this.homeName = homeName;
        this.roomNumber = roomNumber;
        this.address = address;
        this.maxCapacity = maxCapacity;
    }

    public String getHomeId() {
        return homeId;
    }
    public String getHomeName() {
        return homeName;
    }
    public int getMaxCapacity() {
        return maxCapacity;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-25s | Rooms: %2d | Cap: %3d | %s", homeId, homeName, roomNumber, maxCapacity, address);
    }
}