package com.kodcu.rapid.path;

import com.kodcu.rapid.config.DockerClient;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.Response;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Objects;

import static com.kodcu.rapid.util.Constants.NODES;
import static com.kodcu.rapid.util.Networking.deleteResponse;
import static com.kodcu.rapid.util.Networking.getResponse;
import static com.kodcu.rapid.util.Networking.postResponse;
import static jakarta.ws.rs.core.Response.Status.ACCEPTED;

/**
 * Created by hakan on 15/02/2017.
 */
@Path("nodes")
public class Node extends DockerClient {

    @GET
    public Response listNodes(@QueryParam("filters") String filters) throws UnsupportedEncodingException {

        WebTarget target = resource().path("nodes");

        if (Objects.nonNull(filters))
            target = target.queryParam("filters", URLEncoder.encode(filters, "UTF-8"));

        Response response = getResponse(target);
        try {
            String entity = response.readEntity(String.class);
            return Response.status(response.getStatus())
                    .entity(Json.createReader(new StringReader(entity)).read())
                    .build();
        } finally {
            response.close();
        }
    }

    @GET
    @Path("{id}")
    public Response getNode(@PathParam("id") String id) {

        WebTarget target = resource().path(NODES).path(id);

        Response response = getResponse(target);
        try {
            String entity = response.readEntity(String.class);
            return Response.status(response.getStatus())
                    .entity(Json.createReader(new StringReader(entity)).read())
                    .build();
        } finally {
            response.close();
        }
    }


    @DELETE
    @Path("{id}")
    public Response deleteNode(@PathParam("id") String id,
                               @DefaultValue("false") @QueryParam("force") String force) {

        WebTarget target = resource().path(NODES).path(id).queryParam("force", force);
        Response response = deleteResponse(target);

        try {
            if (response.getStatus() == ACCEPTED.getStatusCode())
                return Response.status(response.getStatus())
                        .entity(Json.createObjectBuilder().add("message", id + " node deleted.").build())
                        .build();
            else
                return Response.status(response.getStatus())
                        .entity(response.readEntity(JsonObject.class))
                        .build();
        } finally {
            response.close();
        }
    }

    @POST
    @Path("{id}/update")
    public Response updateNode(@PathParam("id") String id,
                               @QueryParam("version") String version,
                               JsonObject content) {

        WebTarget target = resource().path(NODES).path(id).path("update");

        if (Objects.nonNull(version))
            target = target.queryParam("version", version);

        Response response = postResponse(target, content);
        try {
            if (response.getStatus() == ACCEPTED.getStatusCode())
                return Response.status(response.getStatus())
                        .entity(Json.createObjectBuilder().add("message", id + " node updated.").build())
                        .build();
            else
                return Response.status(response.getStatus())
                        .entity(response.readEntity(JsonObject.class))
                        .build();
        } finally {
            response.close();
        }
    }
}
