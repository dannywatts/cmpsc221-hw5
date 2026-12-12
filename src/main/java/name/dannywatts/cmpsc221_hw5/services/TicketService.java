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

    public List<Ticket> findAll() {return tickets;}
}
