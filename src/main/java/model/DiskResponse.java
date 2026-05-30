package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DiskResponse {

    @JsonProperty("total_space")
    private long totalSpace;

    @JsonProperty("used_space")
    private long usedSpace;

    @JsonProperty("trash_size")
    private long trashSize;

    @JsonProperty("system_folders")
    private Map<String, String> systemFolders;

    private UserInfo user;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class UserInfo {
        private String login;
        private String uid;
        @JsonProperty("display_name")
        private String displayName;
    }
}
