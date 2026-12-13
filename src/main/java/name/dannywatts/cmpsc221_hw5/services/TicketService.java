package name.dannywatts.cmpsc221_hw5.services;

import name.dannywatts.cmpsc221_hw5.models.Ticket;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {
    private final ArrayList<Ticket> tickets;
    private int id;

    public TicketService() {
        tickets = new ArrayList<>();
        id = 1;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public Ticket ticketById(int id) {
        return tickets.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found"));
    }

    public void add(String title, String description, String userCreated) {
        tickets.add(new Ticket(id, userCreated, title, description, "Open"));
        id++;
    }

    public void edit(int id, String title, String description, String status) {
        ticketById(id).setTitle(title);
        ticketById(id).setDescription(description);
        ticketById(id).setStatus(status);

        // Clear resolution data if previously resolved
        ticketById(id).setResolution("");
        ticketById(id).setUserResolved("");
        ticketById(id).setDateResolved(null);
    }

    public void resolve(int id, String resolution, String userResolved) {
        ticketById(id).setStatus("Resolved");
        ticketById(id).setResolution(resolution);
        ticketById(id).setUserResolved(userResolved);
        ticketById(id).setDateResolved(Timestamp.from(Instant.now()));
    }

    public void delete(int id) {
        tickets.remove(ticketById(id));
    }
}
