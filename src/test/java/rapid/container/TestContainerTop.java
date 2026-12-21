package rapid.container;

import org.junit.jupiter.api.Test;

import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonString;
import jakarta.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by hakan on 17/02/2017.
 */
public class TestContainerTop extends ContainerConfig {

    @Test
    public void inspectContainer() {
        final Response listContainers = getResponse(target("containers").path("json"));
        final JsonArray containers = listContainers.readEntity(JsonArray.class);
        final JsonObject container = (JsonObject) containers.get(0);
        final JsonString expectedId = container.getJsonString("Id");

        Response top = getResponse(target("containers").path(expectedId.getString()).path("top"));
        assertEquals(200, top.getStatus());

        final JsonObject actualContainer = top.readEntity(JsonObject.class);
        int expectedProcessSize = 1;
        assertEquals(expectedProcessSize, actualContainer.getJsonArray("Processes").size());
    }
}
