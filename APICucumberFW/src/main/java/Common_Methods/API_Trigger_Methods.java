package Common_Methods;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class API_Trigger_Methods {
    static String headername1 = "Content-Type";
    static String headervalue1 = "application/json";
    static String headername2 = "x-api-key";
    static String headervalue2 = "reqres_2fd3dde8996c4ddf99507b3dbe3fcaa0";

    public static Response Trigger_Post_API(String endpoint, String requestBody) {
        RequestSpecification req_spec = RestAssured.given();
        req_spec.header(headername1, headervalue1);
        req_spec.header(headername2, headervalue2);
        req_spec.body(requestBody);
        Response response = req_spec.post(endpoint);
        return response;
    }

    public static Response Trigger_Put_API(String endpoint, String requestBody) {
        RequestSpecification req_spec = RestAssured.given();
        req_spec.header(headername1, headervalue1);
        req_spec.header(headername2, headervalue2);
        req_spec.body(requestBody);
        Response response = req_spec.put(endpoint);
        return response;
    }

    public static Response Trigger_Get_API(String endpoint) {
        RequestSpecification req_spec = RestAssured.given();
        req_spec.header(headername2, headervalue2);
        Response response = req_spec.get(endpoint);
        return response;
    }

}
