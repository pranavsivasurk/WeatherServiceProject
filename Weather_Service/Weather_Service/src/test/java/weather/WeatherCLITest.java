package weather;

import org.junit.jupiter.api.Test;
import weather.cli.WeatherCLI;
import weather.exception.InvalidLocationException;
import weather.model.Location;
import weather.service.WeatherService;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Starter test file.
 *
 * Final requirement: at least 5 meaningful JUnit test methods in this file.
 * Replace/remove this placeholder as you implement the project.
 */
class WeatherCLITest {

    @Test
    void testHelp() throws InvalidLocationException, FileNotFoundException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);
        WeatherCLI weatherCLI=new WeatherCLI(weatherService);

        String inputHelp="help\nquit\n";
        System.setIn(new ByteArrayInputStream(inputHelp.getBytes()));

        ByteArrayOutputStream result=new ByteArrayOutputStream();
        System.setOut(new PrintStream(result));

        weatherCLI.startInterface();

        assertTrue(result.toString().contains("All Commands Supported Include The Following:"));
        assertTrue(result.toString().contains("help : Lists All Commands & What Actions They Perform"));
    }

    @Test
    void testAllLocations() throws InvalidLocationException, FileNotFoundException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);
        WeatherCLI weatherCLI=new WeatherCLI(weatherService);

        String inputLocations ="locations\nquit\n";
        System.setIn(new ByteArrayInputStream(inputLocations.getBytes()));

        ByteArrayOutputStream result=new ByteArrayOutputStream();
        System.setOut(new PrintStream(result));

        weatherCLI.startInterface();

        assertTrue(result.toString().contains("New York"));
        assertTrue(result.toString().contains("Chicago"));
        assertTrue(result.toString().contains("Los Angeles"));

    }
    @Test
    void testCurrentCommand() throws InvalidLocationException, FileNotFoundException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);
        WeatherCLI weatherCLI=new WeatherCLI(weatherService);

        String inputCurrent ="current Chicago\nquit\n";
        System.setIn(new ByteArrayInputStream(inputCurrent.getBytes()));

        ByteArrayOutputStream result=new ByteArrayOutputStream();
        System.setOut(new PrintStream(result));

        weatherCLI.startInterface();

        assertTrue(result.toString().contains("Temperature"));
        assertTrue(result.toString().contains("Chicago"));
        assertTrue(result.toString().contains("Apparent Temperature"));
        assertTrue(result.toString().contains("Wind Speed"));
        assertTrue(result.toString().contains("Wind Direction"));



    }
    @Test
    void testInvalidCommand() throws InvalidLocationException, FileNotFoundException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);
        WeatherCLI weatherCLI=new WeatherCLI(weatherService);

        String inputCurrent ="Hogwarts\ncurrent hogwarts\nquit\n";
        System.setIn(new ByteArrayInputStream(inputCurrent.getBytes()));

        ByteArrayOutputStream result=new ByteArrayOutputStream();
        System.setOut(new PrintStream(result));

        weatherCLI.startInterface();

        assertTrue(result.toString().contains("Unknown Command, use Help for supported Commands"));
        assertTrue(result.toString().contains("Location Data Error Occurred:"));

    }
    @Test
    void testStrongestWindCommand() throws InvalidLocationException, FileNotFoundException {

        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);
        WeatherCLI weatherCLI=new WeatherCLI(weatherService);

        String inputWinds ="strongestwind\nquit\n";
        System.setIn(new ByteArrayInputStream(inputWinds.getBytes()));

        ByteArrayOutputStream result=new ByteArrayOutputStream();
        System.setOut(new PrintStream(result));

        weatherCLI.startInterface();

        assertTrue(result.toString().contains("city with the strongest winds is"));
        assertTrue(result.toString().contains("wind speeds"));

    }

}
