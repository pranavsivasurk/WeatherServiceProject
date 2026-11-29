package weather.provider;

import weather.exception.WeatherApiException;
import weather.exception.WeatherDataException;
import weather.model.Location;
import weather.model.WeatherData;

public interface WeatherDataProvider {
    public WeatherData getCurrentWeatherData(Location location) throws WeatherApiException, WeatherDataException;

}
