package name.dannywatts.cmpsc221_hw5.controllers;

import name.dannywatts.cmpsc221_hw5.services.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;

@Controller
public class IndexController {
    private final TicketService ticketService;

    public IndexController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tickets", ticketService.getTickets());
        return "index";
    }

    @GetMapping("/ticket/add")
    public String addTicket() {
        return "ticket/add";
    }

    @PostMapping("/ticket/add")
    public String addTicket(@RequestParam String title, @RequestParam String description, Principal principal) {
        String username = "";
        if (principal != null) {
            username = principal.getName();
        }
        ticketService.add(title, description, username);
        return "redirect:/";
    }

    @GetMapping("/ticket/edit/{id}")
    public String editTicket(@PathVariable int id, Model model) {
        model.addAttribute("ticket", ticketService.ticketById(id));
        return "/ticket/edit";
    }

    @PostMapping("/ticket/edit/{id}")
    public String editTicket(@PathVariable int id, @RequestParam String status, @RequestParam(required = false) String title, @RequestParam(required = false) String description, @RequestParam(required = false) String resolution, Principal principal) {
        if (status.equals("Resolved")) {
            ticketService.resolve(id, resolution, principal.getName());
        } else if (status.equals("In progress") || status.equals("Open")) {
            ticketService.edit(id, title, description, status);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid status");
        }
        return "redirect:/";
    }

    @PostMapping("/ticket/delete/{id}")
    public String deleteTicket(@PathVariable int id) {
        ticketService.delete(id);
        return "redirect:/";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
