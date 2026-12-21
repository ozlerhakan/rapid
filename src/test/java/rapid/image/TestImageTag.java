package rapid.image;

import org.junit.jupiter.api.Test;

import jakarta.json.JsonObject;
import jakarta.json.JsonStructure;
import jakarta.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by hakan on 16/02/2017.
 */
public class TestImageTag extends ImageConfig {

    @Test
    public void shouldTagImage() {
        final Response response = postResponse(target("images").path("ubuntu:latest").path("tag").queryParam("repo","ubuntu").queryParam("tag","test"));
        assertEquals(200, response.getStatus());
        response.close();

    }

}