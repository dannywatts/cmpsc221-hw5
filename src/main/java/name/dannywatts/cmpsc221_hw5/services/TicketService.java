package name.dannywatts.cmpsc221_hw5.services;

import name.dannywatts.cmpsc221_hw5.models.Ticket;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {
    private final List<Ticket> tickets = new ArrayList<>();
    private int id = 1;

    public TicketService() {
        for (int i = 0; i < 100; i++) {addTicket("Test", "Test", "admin");}
    }

    public void addTicket(String title, String description, String userCreated) {
        tickets.add(new Ticket(id, userCreated, title, description, "open"));
        id++;
    }

    public void editTicket(int id, String title, String description, String status) {
        findById(id).setTitle(title); // TODO
        findById(id).setDescription(description); // TODO
        findById(id).setStatus(status);
    }

    public void resolveTicket(int id, String resolution, String userResolved) {
        findById(id).setStatus("closed");
        findById(id).setResolution(resolution);
        findById(id).setUserResolved(userResolved);
        findById(id).setDateResolved(Timestamp.from(Instant.now()));
    }

    public void deleteTicket(int id) {
        tickets.remove(findById(id));
    }

    public List<Ticket> findAll() {return tickets;}
    public Ticket findById(int id) {
        return tickets.stream().filter(t -> t.getId() == id).findFirst().orElse(null); // TODO
    }
}
