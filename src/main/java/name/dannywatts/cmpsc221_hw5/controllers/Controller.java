package name.dannywatts.cmpsc221_hw5.controllers;

import name.dannywatts.cmpsc221_hw5.services.TicketService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@org.springframework.stereotype.Controller
public class Controller {
    private final TicketService ticketService;

    public Controller(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tickets", ticketService.findAll());
        return "index";
    }

    @GetMapping("/ticket/add")
    public String addTicket() {
        return "ticket/add";
    }

    @PostMapping("/ticket/add")
    public String addTicket(@RequestParam String title, @RequestParam String description, Principal principal) {
        ticketService.addTicket(title, description, principal.getName());
        return "redirect:/";
    }

    @GetMapping("/ticket/edit/{id}")
    public String editTicket(@PathVariable int id, Model model) {
        model.addAttribute("ticket", ticketService.findById(id));
        return "/ticket/edit";
    }

    @PostMapping("/ticket/edit/{id}")
    public String editTicket(@PathVariable int id, @RequestParam String status, @RequestParam(required = false) String title, @RequestParam(required = false) String description, @RequestParam(required = false) String resolution, Principal principal) {
        if (status.equals("closed")) {
            ticketService.resolveTicket(id, resolution, principal.getName());
        } else {
            ticketService.editTicket(id, title, description, status);
        }
        return "redirect:/";
    }

    @GetMapping("/ticket/delete/{id}")
    public String deleteTicket(@PathVariable int id) {
        ticketService.deleteTicket(id);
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
