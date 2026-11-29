package weather;

import weather.exception.InvalidLocationException;
import weather.exception.WeatherApiException;
import weather.exception.WeatherDataException;
import weather.model.Location;
import weather.model.WeatherData;
import weather.provider.WeatherDataProvider;

public class WeatherDataProviderFailTest implements WeatherDataProvider {
    @Override
    public WeatherData getCurrentWeatherData(Location location)throws WeatherApiException {

        throw new WeatherApiException("Weather API Error");
    }
}
