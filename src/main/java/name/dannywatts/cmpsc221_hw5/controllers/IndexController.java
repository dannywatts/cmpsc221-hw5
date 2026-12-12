package name.dannywatts.cmpsc221_hw5.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class IndexController {
    @GetMapping("/")
    public String index() {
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

    @GetMapping("/ticket/edit/{id}")
    public String editTicket(@PathVariable String id) {
        return "/ticket/edit";
    }

    @GetMapping("/ticket/delete/{id}")
    public String deleteTicket(@PathVariable String id) {
        return "/ticket/delete";
    }
}
