public package com.tripplanner.controller;

import com.tripplanner.model.Trip;
import com.tripplanner.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TripController {

    @Autowired
    private TripService tripService;

    @GetMapping("/trip")
    public String showTripPage(Model model) {
        model.addAttribute("trip", new Trip());
        model.addAttribute("trips", tripService.getAllTrips());
        return "Trip";
    }

    @PostMapping("/saveTrip")
    public String saveTrip(@ModelAttribute("trip") Trip trip) {
        tripService.saveTrip(trip);
        return "redirect:/trip";
    }
}
 tripcontroller {
    
}
