package rapid.image;

import org.junit.jupiter.api.Test;

import jakarta.json.JsonObject;
import jakarta.ws.rs.core.Response;

import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by hakan on 16/02/2017.
 */
public class TestImageCreate extends ImageConfig {

    @Test
    public void shouldCreateImage() {
        final Response response = postResponse(target("images").path("create").queryParam("fromImage","alpine:3.2").queryParam("tag","3.2"));
        assertEquals(200, response.getStatus());
        response.close();
    }

}