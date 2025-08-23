package com.expedia.bookingservicing.navigation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BookingServicingNavigator.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookingservicing/navigation/BookingServicingNavigatorDest;", "", "<init>", "(Ljava/lang/String;I)V", "FLIGHT_CHANGE", "FLIGHT_CANCEL", "FLIGHT_ACCEPT", "SHARED_SERVICING", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingNavigatorDest {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookingServicingNavigatorDest[] $VALUES;
    public static final BookingServicingNavigatorDest FLIGHT_CHANGE = new BookingServicingNavigatorDest("FLIGHT_CHANGE", 0);
    public static final BookingServicingNavigatorDest FLIGHT_CANCEL = new BookingServicingNavigatorDest("FLIGHT_CANCEL", 1);
    public static final BookingServicingNavigatorDest FLIGHT_ACCEPT = new BookingServicingNavigatorDest("FLIGHT_ACCEPT", 2);
    public static final BookingServicingNavigatorDest SHARED_SERVICING = new BookingServicingNavigatorDest("SHARED_SERVICING", 3);

    private static final /* synthetic */ BookingServicingNavigatorDest[] $values() {
        return new BookingServicingNavigatorDest[]{FLIGHT_CHANGE, FLIGHT_CANCEL, FLIGHT_ACCEPT, SHARED_SERVICING};
    }

    static {
        BookingServicingNavigatorDest[] bookingServicingNavigatorDestArr$values = $values();
        $VALUES = bookingServicingNavigatorDestArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(bookingServicingNavigatorDestArr$values);
    }

    private BookingServicingNavigatorDest(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BookingServicingNavigatorDest> getEntries() {
        return $ENTRIES;
    }

    public static BookingServicingNavigatorDest valueOf(String str) {
        return (BookingServicingNavigatorDest) Enum.valueOf(BookingServicingNavigatorDest.class, str);
    }

    public static BookingServicingNavigatorDest[] values() {
        return (BookingServicingNavigatorDest[]) $VALUES.clone();
    }
}
