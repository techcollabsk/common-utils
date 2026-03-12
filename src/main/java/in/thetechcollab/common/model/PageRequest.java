package in.thetechcollab.common.model;


import in.thetechcollab.common.utils.Constants;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PageRequest {

    private Integer offset = 0;
    private Integer limit = 10;
    private String order = Constants.DEFAULT_ORDER;
    private String sort = Constants.DEFAULT_SORT;
    private Integer fromDate = 0;
    private Integer toDate = 0;
    private List<String> entityState;
    private List<String> entityType;
    private List<String> entityId;
    private String search;
    private Boolean records = Boolean.FALSE;

    public Integer getOffset() {
        return offset == null ? 0 : offset;
    }

    public Integer getLimit() {
        return limit == null ? 10 : limit;
    }

    public String getOrder() {
        return order == null ? Constants.DEFAULT_ORDER : order;
    }

    public String getSort() {
        return sort == null ? Constants.DEFAULT_SORT : sort;
    }

    public Integer getFromDate() {
        return fromDate == null ? 0 : fromDate;
    }

    public Integer getToDate() {
        return toDate == null ? 0 : toDate;
    }

    public Boolean getRecords() {
        return records == null ? Boolean.FALSE : records;
    }

    public List<String> getEntityState() {
        return entityState == null ? List.of() : entityState;
    }

    public List<String> getEntityType() {
        return entityType == null ? List.of() : entityType;
    }
}