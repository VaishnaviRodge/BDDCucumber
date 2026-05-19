package POJO.Response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class Post_Res_Lombok_POJO {
        private String name;
        private String job;
        private String id;
        private String createdAt;
        @JsonProperty("_meta")
        private Post_Res_Meta_Lombok_POJO _meta;

}
