package in.thetechcollab.common.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Constants {

    public static final String ALL = "All";
    public static final String DEFAULT_ORDER = "DESC";
    public static final String DEFAULT_SORT = "created";
    public static final String HEADER_USER_AGENT = "user-agent";
    public static final String HEADER_USERID = "x-userId";
    public static final long MILLIS_IN_SECOND = 1000;
    public static final long MILLIS_IN_MINUTE = 60 * MILLIS_IN_SECOND;
    public static final long MILLIS_IN_HOUR   = 60 * MILLIS_IN_MINUTE;
    public static final long MILLIS_IN_DAY    = 24 * MILLIS_IN_HOUR;
    public static final String DATE_FORMAT = "dd/MM/yyyy";
    public static final String YEAR_MONTH_DATE_FORMAT ="yyyy-MM-dd";
    public static final String TIME_FORMAT = "HH:mm";
    public static final long MILLIS_FOR_GMT = 66600000;
    public static final String DEFAULT_TIME_ZONE = "Asia/Kolkata";
    public static final String SUCCESS_STATUS = "Success";
    public static final String CLIENT_IP ="x-client-ip";
    public static final String HEADER_ACCESS_TOKEN = "x-access-token";
    public static final String HEADER_ACCESS_REFRESH_TOKEN_ = "x-access-refresh-token";
    public static final String HEADER_AUTHORIZATION = "x-authorization";
    public static final String HEADER_AUTHORIZATION_REFRESH = "x-refresh-authorization-token";
}
