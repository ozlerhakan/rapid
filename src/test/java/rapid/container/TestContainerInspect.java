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
public class TestContainerInspect extends ContainerConfig {

    @Test
    public void inspectContainer() {
        final Response listContainers = target("containers").path("json").request(MediaType.APPLICATION_JSON).get();
        final JsonArray containers = listContainers.readEntity(JsonArray.class);
        final JsonObject container = (JsonObject) containers.get(0);
        final JsonString expectedId = container.getJsonString("Id");

        Response inspect = getResponse(target("containers").path(expectedId.getString()).path("json"));
        assertEquals(200, inspect.getStatus());

        final JsonObject actualContainer  = inspect.readEntity(JsonObject.class);
        assertEquals(expectedId.getString(), actualContainer.getJsonString("Id").getString());
    }
}
