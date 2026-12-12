package name.dannywatts.cmpsc221_hw5.services;

import name.dannywatts.cmpsc221_hw5.models.Ticket;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {
    private List<Ticket> tickets = new ArrayList<>();

    public TicketService() {
        Ticket ticket = new Ticket(1, "Test", "Test", "Open");
        tickets.add(ticket);
    }

    public List<Ticket> findAll() {return tickets;}
}
