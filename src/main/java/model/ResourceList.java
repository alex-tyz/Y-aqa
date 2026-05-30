package model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResourceList {

    private Integer total;
    private Integer limit;
    private Integer offset;
    private String path;
    private String sort;
    private List<Resource> items;
}