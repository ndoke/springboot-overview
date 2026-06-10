package com.example.springbootoverview.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleEndpointController {
    @Value("${sports.name}")
    private String sports;
    @Value("${player.name}")
    private String player;

    @GetMapping("/workout")
    public String getDailyWorkout() {
        return "In " + sports + ": Run a hard 5k! Lift weights later! " + player;
    }

    @GetMapping("/fortune")
    public String getDailyFortune() {
        return "Get up and conquer the world";
    }
}
