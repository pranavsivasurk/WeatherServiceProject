package weather;

import weather.cli.WeatherCLI;
import weather.model.Location;
import weather.model.WeatherCompareResult;
import weather.provider.OpenMeteoWeatherProvider;
import weather.service.WeatherService;

import java.util.List;

import static java.lang.IO.println;

// STARTER CODE:
// This class intentionally contains several responsibilities.
// Refactor it into the required model, provider, service, and CLI packages.

record TargetLocation(String city, String lat, String lon) {}

public class Main {

    public static void main(String[] args) throws Exception {

        List<Location> locations = List.of(
                new Location("Chicago", 41.85, -87.65),
                new Location("Los Angeles", 34.05, -118.24),
                new Location("New York", 40.71, -74.01)
        );

        OpenMeteoWeatherProvider openMeteoWeatherProvider=new OpenMeteoWeatherProvider();
        WeatherService weatherService=new WeatherService(openMeteoWeatherProvider,locations);
        WeatherCLI weatherCLI=new WeatherCLI(weatherService);

        weatherCLI.startInterface();
    }



}
