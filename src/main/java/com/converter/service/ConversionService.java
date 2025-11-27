package com.converter.service;

import org.springframework.stereotype.Service;

@Service
public class ConversionService {

    public double convertLength(double value, String fromUnit, String toUnit) {
        double meters = toMeters(value, fromUnit);
        return fromMeters(meters, toUnit);
    }

    private double toMeters(double value, String unit) {
        return switch (unit.toLowerCase()) {
            case "millimeter" -> value / 1000.0;
            case "centimeter" -> value / 100.0;
            case "meter" -> value;
            case "kilometer" -> value * 1000.0;
            case "inch" -> value * 0.0254;
            case "foot" -> value * 0.3048;
            case "yard" -> value * 0.9144;
            case "mile" -> value * 1609.344;
            default -> value;
        };
    }

    private double fromMeters(double meters, String unit) {
        return switch (unit.toLowerCase()) {
            case "millimeter" -> meters * 1000.0;
            case "centimeter" -> meters * 100.0;
            case "meter" -> meters;
            case "kilometer" -> meters / 1000.0;
            case "inch" -> meters / 0.0254;
            case "foot" -> meters / 0.3048;
            case "yard" -> meters / 0.9144;
            case "mile" -> meters / 1609.344;
            default -> meters;
        };
    }

    public double convertWeight(double value, String fromUnit, String toUnit) {
        double kilograms = toKilograms(value, fromUnit);
        return fromKilograms(kilograms, toUnit);
    }

    private double toKilograms(double value, String unit) {
        return switch (unit.toLowerCase()) {
            case "milligram" -> value / 1000000.0;
            case "gram" -> value / 1000.0;
            case "kilogram" -> value;
            case "ounce" -> value * 0.0283495;
            case "pound" -> value * 0.453592;
            default -> value;
        };
    }

    private double fromKilograms(double kilograms, String unit) {
        return switch (unit.toLowerCase()) {
            case "milligram" -> kilograms * 1000000.0;
            case "gram" -> kilograms * 1000.0;
            case "kilogram" -> kilograms;
            case "ounce" -> kilograms / 0.0283495;
            case "pound" -> kilograms / 0.453592;
            default -> kilograms;
        };
    }

    public double convertTemperature(double value, String fromUnit, String toUnit) {
        double celsius = toCelsius(value, fromUnit);
        return fromCelsius(celsius, toUnit);
    }

    private double toCelsius(double value, String unit) {
        return switch (unit.toLowerCase()) {
            case "celsius" -> value;
            case "fahrenheit" -> (value - 32) * 5.0 / 9.0;
            case "kelvin" -> value - 273.15;
            default -> value;
        };
    }

    private double fromCelsius(double celsius, String unit) {
        return switch (unit.toLowerCase()) {
            case "celsius" -> celsius;
            case "fahrenheit" -> (celsius * 9.0 / 5.0) + 32;
            case "kelvin" -> celsius + 273.15;
            default -> celsius;
        };
    }
}