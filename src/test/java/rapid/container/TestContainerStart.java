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
public class TestContainerStart extends ContainerConfig {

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
            "    \"date\"\n" +
            "  ],\n" +
            "  \"Image\": \"ubuntu\"" +
            "}";

    @Test
    public void shouldStartContainer()  {
        final WebTarget create = target("containers").path("create").queryParam("name", "joedoe");
        Response createResponse = postResponse(create, body);

        // ubuntu:latest neeeded
        assertEquals(CREATED.getStatusCode(), createResponse.getStatus());
        final JsonObject responseContent = createResponse.readEntity(JsonObject.class);
        createResponse.close();

        final String containerId = responseContent.getJsonString("Id").getString();

        final Response start = postResponse(target("containers").path(containerId).path("start"));
        assertEquals(OK.getStatusCode(), start.getStatus());
        start.close();

        final Response restart = postResponse(target("containers").path(containerId).path("restart"));
        // return body is empty
        assertEquals(OK.getStatusCode(), restart.getStatus());
        restart.close();

        final WebTarget delete = target("containers").path(containerId).queryParam("v", true).queryParam("force", true);
        Response stopped = deleteResponse(delete);
        // return body is empty
        assertEquals(OK.getStatusCode(), stopped.getStatus());
        stopped.close();

    }


}
