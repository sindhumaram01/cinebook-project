package com.cinebook;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MovieController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("movies", List.of(
            "Avatar",
            "Avengers",
            "Pushpa 2",
            "Kalki 2898 AD"
        ));

        return "index";
    }

    @GetMapping("/booking")
    public String booking(
            @RequestParam(defaultValue = "Avatar") String movie,
            Model model) {

        model.addAttribute("selectedMovie", movie);

        return "booking";
    }

    @PostMapping("/confirm")
    public String confirm(
            @RequestParam String movie,
            @RequestParam String time,
            @RequestParam int tickets,
            Model model) {

        if (tickets < 1 || tickets > 10) {
            return "redirect:/booking";
        }

        int price = 150;
        int total = tickets * price;

        model.addAttribute("movie", movie);
        model.addAttribute("time", time);
        model.addAttribute("tickets", tickets);
        model.addAttribute("total", total);

        return "confirmation";
    }
}
      