package POJO.Request;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@JsonPropertyOrder({ "name", "job" }) // Ensures JSON fields appear in this order when serialized
@Getter
@Setter
@ToString // Generates toString() method automatically
@Builder // Enables Builder pattern for object creation
public class Post_Req_Lombok_POJO
{
        private String name;
        private String job;

}
