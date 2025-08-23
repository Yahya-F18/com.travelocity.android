package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FlightTicketingStatus;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETE", "INPROGRESS", "CANCELLED", "VOIDED", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightTicketingStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlightTicketingStatus[] $VALUES;
    public static final FlightTicketingStatus COMPLETE = new FlightTicketingStatus("COMPLETE", 0);
    public static final FlightTicketingStatus INPROGRESS = new FlightTicketingStatus("INPROGRESS", 1);
    public static final FlightTicketingStatus CANCELLED = new FlightTicketingStatus("CANCELLED", 2);
    public static final FlightTicketingStatus VOIDED = new FlightTicketingStatus("VOIDED", 3);
    public static final FlightTicketingStatus NONE = new FlightTicketingStatus(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 4);

    private static final /* synthetic */ FlightTicketingStatus[] $values() {
        return new FlightTicketingStatus[]{COMPLETE, INPROGRESS, CANCELLED, VOIDED, NONE};
    }

    static {
        FlightTicketingStatus[] flightTicketingStatusArr$values = $values();
        $VALUES = flightTicketingStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(flightTicketingStatusArr$values);
    }

    private FlightTicketingStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<FlightTicketingStatus> getEntries() {
        return $ENTRIES;
    }

    public static FlightTicketingStatus valueOf(String str) {
        return (FlightTicketingStatus) Enum.valueOf(FlightTicketingStatus.class, str);
    }

    public static FlightTicketingStatus[] values() {
        return (FlightTicketingStatus[]) $VALUES.clone();
    }
}
