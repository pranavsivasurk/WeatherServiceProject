package weather;

import org.junit.jupiter.api.Test;
import weather.exception.WeatherDataException;
import weather.model.WeatherData;

import static org.junit.jupiter.api.Assertions.*;


public class WeatherDataTest {

    @Test
    public void validWeatherData() throws WeatherDataException {
        WeatherData weatherData=new WeatherData(10.90,17.2,9.5,359);
        assertEquals(10.90, weatherData.getTemperature());
        assertEquals(17.2, weatherData.getApparentTemp());
        assertEquals(9.5, weatherData.getWindSpeed());
        assertEquals(359, weatherData.getWindDirection());

    }
    @Test
    public void invalidWeatherData() throws WeatherDataException{
        assertThrows(WeatherDataException.class,()->{
            WeatherData weatherData=new WeatherData(17.2,17.2,-9.5,361);
        });


    }
}
