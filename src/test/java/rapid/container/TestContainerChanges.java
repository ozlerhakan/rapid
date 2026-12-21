package rapid.container;

import org.junit.jupiter.api.Test;

import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonString;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by hakan on 17/02/2017.
 */
public class TestContainerChanges extends ContainerConfig {

    @Test
    public void shouldInspectContainer() {
        final Response listContainers = target("containers").path("json").request(MediaType.APPLICATION_JSON).get();
        final JsonArray containers = listContainers.readEntity(JsonArray.class);
        final JsonObject runningCurrentContainer = (JsonObject) containers.get(0);
        final JsonString expectedId = runningCurrentContainer.getJsonString("Id");

        Response changes = getResponse(target("containers").path(expectedId.getString()).path("changes"));
        assertEquals(200, changes.getStatus());
    }
}
