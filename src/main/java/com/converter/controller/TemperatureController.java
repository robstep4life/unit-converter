package com.converter.controller;

import com.converter.service.ConversionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/temperature")
public class TemperatureController {

    @Autowired
    private ConversionService conversionService;

    @GetMapping
    public String showTemperatureForm() {
        return "temperature";
    }

    @PostMapping
    public String convertTemperature(
            @RequestParam double value,
            @RequestParam String fromUnit,
            @RequestParam String toUnit,
            Model model) {

        double result = conversionService.convertTemperature(value, fromUnit, toUnit);

        model.addAttribute("originalValue", value);
        model.addAttribute("fromUnit", fromUnit);
        model.addAttribute("toUnit", toUnit);
        model.addAttribute("result", result);
        model.addAttribute("converted", true);

        return "temperature";
    }
}