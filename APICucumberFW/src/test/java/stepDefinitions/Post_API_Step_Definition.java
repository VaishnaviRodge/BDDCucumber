package stepDefinitions;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.Assert;
import Common_Methods.API_Trigger_Methods;
import Common_Methods.Utilities;
import POJO.Request.Post_Req_Lombok_POJO;
import POJO.Response.Post_Res_Lombok_POJO;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import tools.jackson.databind.ObjectMapper;

public class Post_API_Step_Definition {
    File logDir;
    String requestBody;
    String hostname;
    String resource;
    String endpoint;
    int StatusCode;
    Response response;

    @Given("Enter NAME and JOB in request body")
    public void enter_name_and_job_in_request_body() {
        logDir = Utilities.createFolder("Post_API");
        Post_Req_Lombok_POJO objPojo = Post_Req_Lombok_POJO.builder().name("Vaishnavi").job("QA").build();
        ObjectMapper objMap = new ObjectMapper();
        requestBody = objMap.writeValueAsString(objPojo);
        System.out.println(requestBody);
        hostname = "https://reqres.in/";
        resource = "api/users";
        endpoint = hostname + resource;
    }

    @Given("Enter {string} and {string} in request body")
    public void enter_and_in_request_body(String req_name, String req_job) {
        logDir = Utilities.createFolder("Post_API_Data_Driven");
        Post_Req_Lombok_POJO objPojo = Post_Req_Lombok_POJO.builder().name(req_name).job(req_job).build();
        ObjectMapper objMap = new ObjectMapper();
        requestBody = objMap.writeValueAsString(objPojo);
        System.out.println(requestBody);
        hostname = "https://reqres.in/";
        resource = "api/users";
        endpoint = hostname + resource;
    }

    @When("Sent the request payload to Endpoint")
    public void sent_the_request_payload_to_endpoint() {
        response = API_Trigger_Methods.Trigger_Post_API(endpoint, requestBody);
    }

    @Then("Validate Status Code")
    public void validate_status_code() {
        int StatusCode = response.getStatusCode();
        Assert.assertEquals(StatusCode, 201, "Status code validation failed");
    }

    @Then("Validate response body parameters")
    public void validate_response_body_parameters() {
        Post_Res_Lombok_POJO responseBody = response.as(Post_Res_Lombok_POJO.class);

        System.out.println(response.getBody().asString());

        JsonPath jsp_req = new JsonPath(requestBody);
        String req_name = jsp_req.getString("name");
        String req_job = jsp_req.getString("job");

        LocalDateTime currentDate = LocalDateTime.now();
        String expDate = currentDate.toString().substring(0, 11);

        String res_name = responseBody.getName();
        String res_job = responseBody.getJob();
        String res_id = responseBody.getId();
        String res_createdAt = responseBody.getCreatedAt();
        res_createdAt = res_createdAt.substring(0, 11);

        String res_meta_powered_by = responseBody.get_meta().getPowered_by();
        String res_meta_docs_url = responseBody.get_meta().getDocs_url();
        String res_meta_cta_label = responseBody.get_meta().getCta().getLabel();

        Assert.assertEquals(res_name, req_name, "Value of key Name is not as per expectation");
        Assert.assertEquals(res_job, req_job, "Value of key Job is not as per expectation");
        Assert.assertNotNull(res_id, "Id in response is null");
        Assert.assertTrue(res_id.length() >= 1, "Length of Id is not greater than or equal to 1");
        Assert.assertEquals(res_createdAt, expDate, "Date validation failed");
        Assert.assertEquals(res_meta_powered_by, "ReqRes", "powered_by key validation failed");
    }

    @Then("Create the Log File")
    public void create_the_log_file() throws IOException {
        Utilities.createLogFile("TC_Rest_Post_API_With_POJO", logDir, StatusCode, endpoint, requestBody,
            response.getHeaders().toString(), response.getBody().asString());
    }

    @Then("Create the Log File for each User {string}")
    public void create_the_log_file_for_each_user(String req_name) throws IOException {
        Utilities.createLogFile("TC_Rest_Post_API_With_POJO_" + req_name, logDir, StatusCode, endpoint, requestBody,
            response.getHeaders().toString(), response.getBody().asString());
    }

}
