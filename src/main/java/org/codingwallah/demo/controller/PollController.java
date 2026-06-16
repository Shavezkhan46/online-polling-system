package org.codingwallah.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PollController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/create-poll")
    public String createPoll() {
        return "create-poll";
    }

    @GetMapping("/poll-list")
    public String pollList(
            @RequestParam(required = false) String title,
            Model model) {

        model.addAttribute("title", title);
        return "poll-list";
    }

    @GetMapping("/poll-details")
    public String pollDetails() {
        return "poll-details";
    }

    @GetMapping("/vote-confirmation")
    public String voteConfirmation() {
        return "vote-confirmation";
    }
}