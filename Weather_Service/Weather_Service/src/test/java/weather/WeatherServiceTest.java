package weather;

import org.junit.jupiter.api.Test;
import weather.exception.InvalidLocationException;
import weather.exception.WeatherApiException;
import weather.exception.WeatherDataException;
import weather.model.*;
import weather.service.WeatherService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Starter test file.
 *
 * Final requirement: at least 8 meaningful JUnit test methods in this file.
 * Replace/remove this placeholder as you implement the project.
 */
class WeatherServiceTest {

    @Test
    public void testValidLocationData() throws InvalidLocationException, WeatherDataException, WeatherApiException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);

        WeatherData weatherData = weatherService.getWeatherData("New York");

        assertEquals(85.00, weatherData.getTemperature());
        assertEquals(85.00, weatherData.getApparentTemp());
        assertEquals(10.5, weatherData.getWindSpeed());
        assertEquals(20, weatherData.getWindDirection());
    }

    @Test
    public void testInvalidLocationData() throws InvalidLocationException, WeatherDataException, WeatherApiException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);


        assertThrows(InvalidLocationException.class, () -> {
            WeatherData weatherData = weatherService.getWeatherData("Hogwarts");
        });
    }

    @Test
    public void testIsLocationSupported() throws InvalidLocationException, WeatherDataException, WeatherApiException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);

        assertTrue(weatherService.isLocationSupported("Chicago"));
        assertFalse(weatherService.isLocationSupported("Hogwarts"));
    }

    @Test
    public void testCompare() throws InvalidLocationException, WeatherDataException, WeatherApiException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);

        WeatherCompareResult weatherCompareResult = weatherService.compareLocations("Chicago", "New York");

        WeatherData result1 = weatherCompareResult.weatherData1();
        WeatherData result2 = weatherCompareResult.weatherData2();

        assertEquals(80.00, result1.getApparentTemp());
        assertEquals(85.00, result2.getApparentTemp());


    }

    @Test
    void invalidCompare() throws InvalidLocationException, WeatherDataException, WeatherApiException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);


        assertThrows(InvalidLocationException.class, () -> {
            WeatherCompareResult weatherCompareResult = weatherService.compareLocations("Chicago", "Hogwarts");
        });


    }

    @Test
    public void summary() throws InvalidLocationException, WeatherDataException, WeatherApiException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);
        WeatherSummary weatherSummary=weatherService.getSummaryDetails("Chicago");

        assertEquals("Chicago",weatherSummary.city());
        assertEquals(85.00,weatherSummary.temperature());
        assertEquals(80.00,weatherSummary.apparentTemperature());
        assertEquals(5.5,weatherSummary.windSpeed());
        assertEquals("North", weatherSummary.windDirection());
    }

    @Test
    public void invalidSummary() throws InvalidLocationException, WeatherDataException, WeatherApiException{
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);


        assertThrows(InvalidLocationException.class, () -> {
            WeatherSummary weatherSummary=weatherService.getSummaryDetails("InvalidName");
        });
    }

    @Test
    public void testStrongestWind() throws InvalidLocationException, WeatherDataException, WeatherApiException{
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        TestDataProvider testDataProvider = new TestDataProvider();

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherService weatherService = new WeatherService(testDataProvider, locations);

        StrongestWindResult strongestWindResult=weatherService.findStrongestWind();
        assertEquals("Los Angeles", strongestWindResult.city());
        assertEquals(15.5, strongestWindResult.windSpeed());
    }
    @Test
    public void testProviderFailure() throws WeatherApiException, InvalidLocationException {
        Location location1 = new Location("Chicago", 41.88, -87.63);
        Location location2 = new Location("Los Angeles", 34.05, -118.24);
        Location location3 = new Location("New York", 40.71, -74.01);

        List<Location> locations = new ArrayList<>();
        locations.add(location1);
        locations.add(location2);
        locations.add(location3);

        WeatherDataProviderFailTest weatherDataProviderFailTest=new WeatherDataProviderFailTest();

        WeatherService weatherService = new WeatherService(weatherDataProviderFailTest, locations);
        assertThrows(WeatherApiException.class, () -> {
            WeatherData weatherData=weatherService.getWeatherData("New York");
        });
        }
}
