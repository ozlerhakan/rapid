package rapid.container;

import org.junit.jupiter.api.Test;

import jakarta.json.JsonObject;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.Response;

import static jakarta.ws.rs.core.Response.Status.CREATED;
import static jakarta.ws.rs.core.Response.Status.OK;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by hakan on 16/02/2017.
 */
public class TestContainerKill extends ContainerConfig {

    private static String body = "{\n" +
            "  \"Hostname\": \"\",\n" +
            "  \"Domainname\": \"\",\n" +
            "  \"User\": \"\",\n" +
            "  \"AttachStdin\": false,\n" +
            "  \"AttachStdout\": true,\n" +
            "  \"AttachStderr\": true,\n" +
            "  \"Tty\": false,\n" +
            "  \"OpenStdin\": false,\n" +
            "  \"StdinOnce\": false,\n" +
            "  \"Cmd\": [\n" +
            "  \"sleep\",\"10000\"" +
            "  ],\n" +
            "  \"Image\": \"ubuntu\"" +
            "}";

    @Test
    public void shouldKillContainer() {
        final WebTarget create = target("containers").path("create").queryParam("name", "killjoe");
        Response createResponse = postResponse(create, body);

        // ubuntu:latest neeeded
        assertEquals(CREATED.getStatusCode(), createResponse.getStatus());
        final JsonObject responseContent = createResponse.readEntity(JsonObject.class);
        final String containerId = responseContent.getJsonString("Id").getString();
        createResponse.close();

        final Response start = postResponse(target("containers").path(containerId).path("start"));
        assertEquals(OK.getStatusCode(), start.getStatus());
        start.close();

        final Response kill = postResponse(target("containers").path(containerId).path("kill").queryParam("signal", "KILL"));
        // return body is empty
        assertEquals(OK.getStatusCode(), start.getStatus());
        start.close();

        final WebTarget target = target("containers").path(containerId).queryParam("v", true).queryParam("force", true);
        Response response = deleteResponse(target);
        assertEquals(OK.getStatusCode(), response.getStatus());

    }


}
