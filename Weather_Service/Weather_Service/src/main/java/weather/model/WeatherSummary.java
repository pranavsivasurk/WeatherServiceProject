package weather.model;

public record WeatherSummary(
        String city,
        double temperature,
        double apparentTemperature,
        double windSpeed,
        String windDirection) {

}
