package weather;

import org.junit.jupiter.api.Test;
import weather.exception.InvalidLocationException;
import weather.model.Location;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class LocationTest {

    @Test
    public void testValidLocation() throws InvalidLocationException{

        Location location=new Location("Chicago",41.88,-87.63);

        assertEquals("Chicago",location.getCity());
        assertEquals(41.88,location.getLatitude());
        assertEquals(-87.63,location.getLongitude());

    }
}
