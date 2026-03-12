package in.thetechcollab.common.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListResponseDTO <T>  {

    private Long total;
    private Map<String, Object> entityTypeCounts;
    private Map<String, Object> entityStateCounts;
    private Map<String,Object> additionalInfo;
    private List<T> records;
}