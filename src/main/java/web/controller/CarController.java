package web.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.service.CarService;

import java.util.Optional;

@Controller
public class CarController {
    @Autowired
    public CarService carService;

    @GetMapping("/cars")
    public String carController(@RequestParam(value = "count")Optional<Integer> count, Model model){

            model.addAttribute("Car",carService.getCar(count.orElse(0)));

        return "cars";
    }
}
