package com.expedia.bookings.data.packages;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageApiError.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageApiError;", "", "<init>", "()V", "errorCode", "Lcom/expedia/bookings/data/packages/PackageApiError$Code;", "getErrorCode", "()Lcom/expedia/bookings/data/packages/PackageApiError$Code;", "Code", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageApiError {

    @NotNull
    private final Code errorCode = Code.pkg_unknown_error;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PackageApiError.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/PackageApiError$Code;", "", "<init>", "(Ljava/lang/String;I)V", "no_internet", "search_response_null", "pkg_unknown_error", "pkg_destination_resolution_failed", "pkg_origin_resolution_failed", "pkg_flight_no_longer_available", "pkg_invalid_checkin_checkout_dates", "pkg_piid_expired", "pkg_no_flights_available", "pkg_pss_downstream_service_timeout", "pkg_too_many_children_in_lap", "pkg_hotel_no_longer_available", "pkg_error_code_not_mapped", "pkg_search_from_date_too_near", "CO_VID_PKG_STOP_SELL", "mid_could_not_find_results", "mid_internal_server_error", "mid_fss_hotel_unavailable_for_red_eye_flight", "mid_no_offers_post_filtering", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Code {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Code[] $VALUES;
        public static final Code no_internet = new Code("no_internet", 0);
        public static final Code search_response_null = new Code("search_response_null", 1);
        public static final Code pkg_unknown_error = new Code("pkg_unknown_error", 2);
        public static final Code pkg_destination_resolution_failed = new Code("pkg_destination_resolution_failed", 3);
        public static final Code pkg_origin_resolution_failed = new Code("pkg_origin_resolution_failed", 4);
        public static final Code pkg_flight_no_longer_available = new Code("pkg_flight_no_longer_available", 5);
        public static final Code pkg_invalid_checkin_checkout_dates = new Code("pkg_invalid_checkin_checkout_dates", 6);
        public static final Code pkg_piid_expired = new Code("pkg_piid_expired", 7);
        public static final Code pkg_no_flights_available = new Code("pkg_no_flights_available", 8);
        public static final Code pkg_pss_downstream_service_timeout = new Code("pkg_pss_downstream_service_timeout", 9);
        public static final Code pkg_too_many_children_in_lap = new Code("pkg_too_many_children_in_lap", 10);
        public static final Code pkg_hotel_no_longer_available = new Code("pkg_hotel_no_longer_available", 11);
        public static final Code pkg_error_code_not_mapped = new Code("pkg_error_code_not_mapped", 12);
        public static final Code pkg_search_from_date_too_near = new Code("pkg_search_from_date_too_near", 13);
        public static final Code CO_VID_PKG_STOP_SELL = new Code("CO_VID_PKG_STOP_SELL", 14);
        public static final Code mid_could_not_find_results = new Code("mid_could_not_find_results", 15);
        public static final Code mid_internal_server_error = new Code("mid_internal_server_error", 16);
        public static final Code mid_fss_hotel_unavailable_for_red_eye_flight = new Code("mid_fss_hotel_unavailable_for_red_eye_flight", 17);
        public static final Code mid_no_offers_post_filtering = new Code("mid_no_offers_post_filtering", 18);

        private static final /* synthetic */ Code[] $values() {
            return new Code[]{no_internet, search_response_null, pkg_unknown_error, pkg_destination_resolution_failed, pkg_origin_resolution_failed, pkg_flight_no_longer_available, pkg_invalid_checkin_checkout_dates, pkg_piid_expired, pkg_no_flights_available, pkg_pss_downstream_service_timeout, pkg_too_many_children_in_lap, pkg_hotel_no_longer_available, pkg_error_code_not_mapped, pkg_search_from_date_too_near, CO_VID_PKG_STOP_SELL, mid_could_not_find_results, mid_internal_server_error, mid_fss_hotel_unavailable_for_red_eye_flight, mid_no_offers_post_filtering};
        }

        static {
            Code[] codeArr$values = $values();
            $VALUES = codeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(codeArr$values);
        }

        private Code(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Code> getEntries() {
            return $ENTRIES;
        }

        public static Code valueOf(String str) {
            return (Code) Enum.valueOf(Code.class, str);
        }

        public static Code[] values() {
            return (Code[]) $VALUES.clone();
        }
    }

    @NotNull
    public final Code getErrorCode() {
        return this.errorCode;
    }
}
