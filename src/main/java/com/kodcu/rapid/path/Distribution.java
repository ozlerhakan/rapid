package com.kodcu.rapid.path;

import com.kodcu.rapid.config.DockerClient;

import jakarta.json.JsonObject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.PathSegment;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;

import static com.kodcu.rapid.util.Networking.getResponse;

/**
 * Created by hakan on 11/09/2017
 */
@Path("distribution")
public class Distribution extends DockerClient {

    @GET
    @Path("{params:.+}/json")
    public Response listContainers(@PathParam("params") List<PathSegment> params) {

        String path = params.stream().map(PathSegment::getPath).collect(Collectors.joining("/"));
        WebTarget target = resource().path("distribution").path(path).path("json");

        Response response = getResponse(target);

        try {
            return Response.status(response.getStatus()).entity(response.readEntity(JsonObject.class)).build();
        } finally {
            response.close();
        }
    }
}
