package rapid.container;

import org.junit.jupiter.api.Test;

import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.ws.rs.core.Response;

import static jakarta.ws.rs.core.Response.Status.OK;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by hakan on 16/02/2017.
 */
public class TestContainerList extends ContainerConfig {

    @Test
    public void shouldListRunningContainers() {
        final Response response = getResponse(target("containers").path("json"));
        assertEquals(OK.getStatusCode(), response.getStatus());
        final JsonArray responseContent = response.readEntity(JsonArray.class);
        int expected = 1;
        assertEquals(expected, responseContent.size());
        response.close();
    }

    @Test
    public void shouldListAllContainers() {
        final Response response = getResponse(target("containers").path("json").queryParam("all", true));
        assertEquals(OK.getStatusCode(), response.getStatus());
        final JsonArray responseContent = response.readEntity(JsonArray.class);
        int expected = 1;
        assertEquals(expected, responseContent.size());
        response.close();
    }

    @Test
    public void shouldListContainersWithSize() {
        final Response response = getResponse(target("containers").path("json").queryParam("size", true));
        assertEquals(OK.getStatusCode(), response.getStatus());
        final JsonArray responseContent = response.readEntity(JsonArray.class);
        int expected = 1;
        assertEquals(expected, responseContent.size());
        //JsonObject obj = (JsonObject) responseContent.get(0);
        //assertThat(true, is(obj.containsKey("SizeRw")));
        response.close();
    }

    @Test
    public void shouldListContainersWithLimit() {
        final Response response = getResponse(target("containers").path("json").queryParam("limit", 1));
        assertEquals(OK.getStatusCode(), response.getStatus());
        final JsonArray responseContent = response.readEntity(JsonArray.class);
        int expected = 1;
        assertEquals(responseContent.size(), expected);
        response.close();
    }
}
