package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Resource {

    private String path;
    private String name;
    private String type;

    @JsonProperty("mime_type")
    private String mimeType;

    private long size;
    private String md5;

    @JsonProperty("created")
    private String created;

    @JsonProperty("modified")
    private String modified;

    @JsonProperty("public_key")
    private String publicKey;

    @JsonProperty("public_url")
    private String publicUrl;

    @JsonProperty("custom_properties")
    private Map<String, String> customProperties;


    @JsonProperty("_embedded")
    private ResourceList embedded;
}