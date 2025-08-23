package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUITripsResponseStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsResponseStatus;", "", "<init>", "(Ljava/lang/String;I)V", "FAIL", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsResponseStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITripsResponseStatus[] $VALUES;
    public static final SDUITripsResponseStatus FAIL = new SDUITripsResponseStatus("FAIL", 0);
    public static final SDUITripsResponseStatus SUCCESS = new SDUITripsResponseStatus(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1);

    private static final /* synthetic */ SDUITripsResponseStatus[] $values() {
        return new SDUITripsResponseStatus[]{FAIL, SUCCESS};
    }

    static {
        SDUITripsResponseStatus[] sDUITripsResponseStatusArr$values = $values();
        $VALUES = sDUITripsResponseStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITripsResponseStatusArr$values);
    }

    private SDUITripsResponseStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUITripsResponseStatus> getEntries() {
        return $ENTRIES;
    }

    public static SDUITripsResponseStatus valueOf(String str) {
        return (SDUITripsResponseStatus) Enum.valueOf(SDUITripsResponseStatus.class, str);
    }

    public static SDUITripsResponseStatus[] values() {
        return (SDUITripsResponseStatus[]) $VALUES.clone();
    }
}
