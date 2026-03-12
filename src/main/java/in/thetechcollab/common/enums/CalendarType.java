package in.thetechcollab.common.enums;

import lombok.Getter;

@Getter
public enum CalendarType {

    DAY("Day"),
    WEEK("Week"),
    MONTH("Month"),
    YEAR("Year");

    private final String value;

    CalendarType(String value){
        this.value = value;
    }

}
