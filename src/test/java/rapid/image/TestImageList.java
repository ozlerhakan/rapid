package rapid.image;

import org.junit.jupiter.api.Test;

import jakarta.json.JsonArray;
import jakarta.ws.rs.core.Response;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Created by hakan on 16/02/2017.
 */
public class TestImageList extends ImageConfig {

    @Test
    public void shouldListImages() {
        final Response response = getResponse(target("images").path("json"));
        assertEquals(200, response.getStatus());
        final JsonArray responseContent = response.readEntity(JsonArray.class);
        response.close();
    }

    @Test
    public void shouldListUbuntuImages() {
        try {
            String filter = "{\"reference\":{\"ubuntu\":true}}";
            String encode = URLEncoder.encode(filter, "UTF-8");
            final Response response = getResponse(target("images").path("json").queryParam("filters", encode));
            System.out.println(response);
            assertEquals(200, response.getStatus());
            response.close();

        } catch (UnsupportedEncodingException e) {
            fail();
        }
    }

    @Test
    public void shouldImagesListEmpty() {
        try {

            String filter = "{\"reference\":{\"ubuntuss\":true}}";
            String encode = URLEncoder.encode(filter, "UTF-8");
            final Response response = getResponse(target("images").path("json").queryParam("filters", encode));
            System.out.println(response);
            assertEquals(200, response.getStatus());
            final String responseContent = response.readEntity(String.class);
            System.out.println(responseContent);
//            assertThat(0, is(responseContent.size()));
            response.close();

        } catch (UnsupportedEncodingException e) {
            fail();
        }

    }

}