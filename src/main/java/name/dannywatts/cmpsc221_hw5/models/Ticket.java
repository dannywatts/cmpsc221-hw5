package name.dannywatts.cmpsc221_hw5.models;

import java.sql.Timestamp;

public class Ticket {
    private final int id;
    private String title;
    private String description;
    private String status;
    private String resolution;
    private final String userCreated;
    private String userResolved;
    private Timestamp dateResolved;

    public Ticket(int id, String title, String description, String status, String userCreated) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.userCreated = userCreated;
    }

    public int getId() {return id;}
    public String getTitle() {return title;}
    public String getDescription() {return description;}
    public String getStatus() {return status;}
    public String getUserCreated() {return userCreated;}

    public void setTitle(String title) {this.title = title;}
    public void setDescription(String description) {this.description = description;}
    public void setStatus(String status) {this.status = status;}

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public String getUserResolved() {
        return userResolved;
    }

    public void setUserResolved(String userResolved) {
        this.userResolved = userResolved;
    }

    public Timestamp getDateResolved() {
        return dateResolved;
    }

    public void setDateResolved(Timestamp dateResolved) {
        this.dateResolved = dateResolved;
    }
}
