package org.example.security3.controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @GetMapping
    public String testing(){
        return "Hello world";
    }

    String weather = "sunny";

    List<String> weatherList = List.of("sunny", "cloudy", "rainy", "snowy");

//    System.out.println(weatherList.get(0));

}
