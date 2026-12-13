package name.dannywatts.cmpsc221_hw5.models;

import java.sql.Timestamp;

public class Ticket {
    private final int id;
    private final String userCreated;
    private String title;
    private String description;
    private String status;
    private String userResolved;
    private Timestamp dateResolved;
    private String resolution;

    public Ticket(int id, String userCreated, String title, String description, String status) {
        this.id = id;
        this.userCreated = userCreated;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public int getId() {
        return id;
    }
    public String getUserCreated() {
        return userCreated;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getStatus() {
        return status;
    }
    public String getUserResolved() {
        return userResolved;
    }
    public Timestamp getDateResolved() {
        return dateResolved;
    }
    public String getResolution() {
        return resolution;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setUserResolved(String userResolved) {
        this.userResolved = userResolved;
    }
    public void setDateResolved(Timestamp dateResolved) {
        this.dateResolved = dateResolved;
    }
    public void setResolution(String resolution) {
        this.resolution = resolution;
    }
}
