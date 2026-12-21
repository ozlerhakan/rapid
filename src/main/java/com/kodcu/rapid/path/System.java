package com.kodcu.rapid.path;

import com.kodcu.rapid.config.DockerClient;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonStructure;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.Response;

import static com.kodcu.rapid.util.Networking.getResponse;
import static com.kodcu.rapid.util.Networking.postResponse;

/**
 * Created by Hakan on 2/12/2016.
 */
@Path("")
public class System extends DockerClient {

    @POST
    @Path("auth")
    public JsonObject getAuth(JsonObject content) {
        WebTarget target = resource().path("auth");
        Response response = postResponse(target, content);
        JsonObject entity = response.readEntity(JsonObject.class);
        response.close();
        return entity;
    }

    @GET
    @Path("version")
    public JsonObject getVersion() {
        WebTarget target = resource().path("version");
        Response response = getResponse(target);
        JsonObject entity = response.readEntity(JsonObject.class);
        response.close();
        return entity;
    }

    @GET
    @Path("info")
    public JsonObject getInfo() {
        WebTarget target = resource().path("info");
        Response response = getResponse(target);
        JsonObject entity = response.readEntity(JsonObject.class);
        response.close();
        return entity;
    }

    @GET
    @Path("_ping")
    public JsonStructure ping() {
        WebTarget target = resource().path("_ping");
        Response response = getResponse(target);
        JsonStructure entity;
        if (response.getStatus() == 200) {
            String value = response.readEntity(String.class);
            entity = Json.createObjectBuilder().add("message", value).build();
        }
        else
            entity = response.readEntity(JsonObject.class);
        response.close();
        return entity;
    }

    @GET
    @Path("system/df")
    public JsonObject df() {
        WebTarget target = resource().path("system").path("df");
        Response response = getResponse(target);
        JsonObject entity = response.readEntity(JsonObject.class);
        response.close();
        return entity;
    }

}
