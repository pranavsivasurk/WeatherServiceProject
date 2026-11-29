package weather.model;

import weather.exception.InvalidLocationException;

public class Location {

    private final String city;
    private final double longitude;
    private final double latitude;

    public Location(String city, Double latitude, Double longitude) throws InvalidLocationException {
        if(city==null || city.isEmpty())
        {
            throw new InvalidLocationException("Enter a valid City Name:"+ city);
        }
        if(latitude>90 || latitude<-90) {
            throw new InvalidLocationException("Enter a valid latitude value (Must be between -90 and 90)" + latitude);
        }
        if(longitude>180 || longitude<-180){
            throw new InvalidLocationException("Enter a valid longitude value (Must be between -180 and 180) "+ longitude);
        }
        this.city=city;
        this.latitude = latitude;
        this.longitude = longitude;

    }

    public String getCity() {
        return city;
    }

    public Double getLongitude() {
        return longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

}
