package in.thetechcollab.common.utils;

import in.thetechcollab.common.model.PageRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RequestValidate {

    public static boolean dateRangeValidate(long fromDate, long toDate){
        return fromDate != 0 && toDate != 0;
    }
    public static boolean dateRangeValidate(PageRequest paramRequest){
        return paramRequest.getFromDate() != 0 && paramRequest.getToDate() != 0;
    }

    public static boolean paginationValidate(int limit, int offset){
        return limit > 0 && offset >= 0;
    }

    public static boolean paginationValidate(PageRequest paramRequest){
        return paramRequest.getLimit()>0 && paramRequest.getOffset()>=0;
    }

}
