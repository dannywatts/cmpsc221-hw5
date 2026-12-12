package name.dannywatts.cmpsc221_hw5.services;

import name.dannywatts.cmpsc221_hw5.models.Ticket;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {
    private final List<Ticket> tickets = new ArrayList<>();
    private int id = 1;

    public TicketService() {
        addTicket("Test", "Test");
    }

    public void addTicket(String title, String description) {
        tickets.add(new Ticket(id, title, description, "open"));
        id++;
    }

    public void editTicket(int id, String title, String description, String status) {
        findById(id).setTitle(title); // TODO
        findById(id).setDescription(description); // TODO
        findById(id).setStatus(status);
    }

    public void deleteTicket(int id) {
        tickets.remove(findById(id));
    }

    public List<Ticket> findAll() {return tickets;}
    public Ticket findById(int id) {
        return tickets.stream().filter(t -> t.getId() == id).findFirst().orElse(null); // TODO
    }
}
