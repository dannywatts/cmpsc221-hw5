package name.dannywatts.cmpsc221_hw5.controllers;

import name.dannywatts.cmpsc221_hw5.services.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.sql.Timestamp;
import java.time.Instant;

@Controller
public class IndexController {
    private final TicketService service;

    public IndexController(TicketService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tickets", service.findAll());
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

//    @GetMapping("/logout")
//    public String logout() {
//        return "logout";
//    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/ticket/add")
    public String addTicket() {
        return "ticket/add";
    }

    @PostMapping("/ticket/add")
    public String addTicket(@RequestParam String title, @RequestParam String description, Principal principal) {
        service.addTicket(title, description, principal.getName());
        return "redirect:/";
    }

    @GetMapping("/ticket/edit/{id}")
    public String editTicket(@PathVariable int id, Model model) {
        model.addAttribute("ticket", service.findById(id));
        return "/ticket/edit";
    }

    @PostMapping("/ticket/edit/{id}")
    public String editTicket(@PathVariable int id, @RequestParam(required = false) String title, @RequestParam(required = false) String description, @RequestParam String status, @RequestParam(required = false) String resolution, Principal principal) {
        if (status.equals("closed")) {
            service.resolveTicket(id, resolution, principal.getName(), Timestamp.from(Instant.now()));
        } else {
            service.editTicket(id, title, description, status);
        }
        return "redirect:/";
    }

    @GetMapping("/ticket/delete/{id}")
    public String deleteTicket(@PathVariable int id) {
        service.deleteTicket(id);
        return "redirect:/";
    }
}
