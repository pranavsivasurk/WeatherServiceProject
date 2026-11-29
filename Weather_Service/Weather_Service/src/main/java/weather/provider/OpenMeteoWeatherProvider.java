package weather.provider;

import weather.exception.WeatherApiException;
import weather.exception.WeatherDataException;
import weather.model.Location;
import weather.model.WeatherData;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.IO.println;

public class OpenMeteoWeatherProvider implements WeatherDataProvider{


    @Override
    public WeatherData getCurrentWeatherData(Location location) throws WeatherApiException, WeatherDataException {

        String responseJson=meteoWeatherApi(location);

        double temp=parseTemperature(responseJson);
        double apparentTemp=parseApparentTemp(responseJson);
        double windSpeed=parseWindSpeed(responseJson);
        int windDir=parseWindDirection(responseJson);

        return new WeatherData(temp,apparentTemp,windSpeed,windDir);
    }

    public String meteoWeatherApi(Location location) throws WeatherApiException {

        try (HttpClient client = HttpClient.newHttpClient()) {

            String url = "https://api.open-meteo.com/v1/forecast?latitude=" + location.getLatitude()
                    + "&longitude=" + location.getLongitude()
                    + "&current=temperature_2m,apparent_temperature,wind_speed_10m,wind_direction_10m&temperature_unit=fahrenheit";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return response.body();

            } else {
                throw new WeatherApiException("Response is not successful for Api call, with status code:" + response.statusCode());
            }


        } catch (WeatherApiException | IOException | InterruptedException e) {
            throw new WeatherApiException("Unable to Retreive the Api Response: "+e.getMessage());
        }


    }

    static double parseTemperature(String json) throws WeatherDataException {
        Pattern pattern = Pattern.compile("\"temperature_2m\":\\s*([0-9.-]+)");
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }

        throw new WeatherDataException("No Temperature Retrieved from Weather Api");
    }

    static double parseApparentTemp(String json) throws WeatherDataException {
        Pattern pattern = Pattern.compile("\"apparent_temperature\":\\s*([0-9.-]+)");
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }

        throw new WeatherDataException("No Apparent Temperature Retrieved from Weather Api");
    }

    static double parseWindSpeed(String json) throws WeatherDataException {
        Pattern pattern = Pattern.compile("\"wind_speed_10m\":\\s*([0-9.-]+)");
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }

        throw new WeatherDataException("No Wind Speed Retrieved from Weather Api");
    }

    static int parseWindDirection(String json) throws WeatherDataException {
        Pattern pattern = Pattern.compile("\"wind_direction_10m\":\\s*([0-9.-]+)");
        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }

        throw new WeatherDataException("No Wind Direction Retrieved from Weather Api");
    }




}
