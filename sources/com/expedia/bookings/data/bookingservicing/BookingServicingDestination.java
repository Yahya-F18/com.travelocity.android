package com.expedia.bookings.data.bookingservicing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BookingServicingDestination.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/bookingservicing/BookingServicingDestination;", "", "<init>", "(Ljava/lang/String;I)V", "FLIGHT_CHANGE", "FLIGHT_CANCEL", "FLIGHT_ACCEPT", "LODGING_CHANGE", "SHARED_SERVICING", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BookingServicingDestination {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookingServicingDestination[] $VALUES;
    public static final BookingServicingDestination FLIGHT_CHANGE = new BookingServicingDestination("FLIGHT_CHANGE", 0);
    public static final BookingServicingDestination FLIGHT_CANCEL = new BookingServicingDestination("FLIGHT_CANCEL", 1);
    public static final BookingServicingDestination FLIGHT_ACCEPT = new BookingServicingDestination("FLIGHT_ACCEPT", 2);
    public static final BookingServicingDestination LODGING_CHANGE = new BookingServicingDestination("LODGING_CHANGE", 3);
    public static final BookingServicingDestination SHARED_SERVICING = new BookingServicingDestination("SHARED_SERVICING", 4);

    private static final /* synthetic */ BookingServicingDestination[] $values() {
        return new BookingServicingDestination[]{FLIGHT_CHANGE, FLIGHT_CANCEL, FLIGHT_ACCEPT, LODGING_CHANGE, SHARED_SERVICING};
    }

    static {
        BookingServicingDestination[] bookingServicingDestinationArr$values = $values();
        $VALUES = bookingServicingDestinationArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(bookingServicingDestinationArr$values);
    }

    private BookingServicingDestination(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BookingServicingDestination> getEntries() {
        return $ENTRIES;
    }

    public static BookingServicingDestination valueOf(String str) {
        return (BookingServicingDestination) Enum.valueOf(BookingServicingDestination.class, str);
    }

    public static BookingServicingDestination[] values() {
        return (BookingServicingDestination[]) $VALUES.clone();
    }
}
