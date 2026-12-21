package rapid;


import com.kodcu.rapid.util.Networking;
import org.glassfish.jersey.test.JerseyTest;

import jakarta.json.JsonObject;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.concurrent.ExecutionException;

import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON_TYPE;

/**
 * Created by hakan on 19/02/2017.
 */
public class Config extends JerseyTest {

    protected Response getResponse(WebTarget target) {
        return Networking.getResponse(target);
    }

    protected Response postResponse(WebTarget target, JsonObject content) {
        return Networking.postResponse(target, content);
    }

    protected Response postResponse(WebTarget target, String content) {
        return Networking.postResponse(target, content);
    }

    protected Response postResponse(WebTarget target) {
        return Networking.postResponse(target);
    }

    protected Response deleteResponse(WebTarget target) {
        return Networking.deleteResponse(target);
    }

    public static Response getAsycResponse(WebTarget target) throws ExecutionException, InterruptedException {
        return Networking.getAsycResponse(target);
    }

    public static Response postAsycResponse(WebTarget target, String content) throws ExecutionException, InterruptedException {
        return Networking.postAsycResponse(target, content);
    }

    public static Response postAsycResponse(WebTarget target) throws ExecutionException, InterruptedException {
        return Networking.postAsycResponse(target);
    }

    public static Response deleteAsycResponse(WebTarget target) throws ExecutionException, InterruptedException {
        return Networking.deleteAsycResponse(target);
    }
}
