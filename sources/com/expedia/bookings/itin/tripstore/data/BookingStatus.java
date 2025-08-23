package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Itin.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/BookingStatus;", "", "<init>", "(Ljava/lang/String;I)V", "BOOKED", "CANCELLED", "SAVED", "PENDING", "UNBOOKED", "PARTIALLY_FAILED", "UNKNOWN", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class BookingStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookingStatus[] $VALUES;

    @InterfaceC55851c("BOOKED")
    public static final BookingStatus BOOKED = new BookingStatus("BOOKED", 0);

    @InterfaceC55851c("CANCELLED")
    public static final BookingStatus CANCELLED = new BookingStatus("CANCELLED", 1);

    @InterfaceC55851c("SAVED")
    public static final BookingStatus SAVED = new BookingStatus("SAVED", 2);

    @InterfaceC55851c("PENDING")
    public static final BookingStatus PENDING = new BookingStatus("PENDING", 3);

    @InterfaceC55851c("UNBOOKED")
    public static final BookingStatus UNBOOKED = new BookingStatus("UNBOOKED", 4);

    @InterfaceC55851c("PARTIALLY_FAILED")
    public static final BookingStatus PARTIALLY_FAILED = new BookingStatus("PARTIALLY_FAILED", 5);

    @InterfaceC55851c("UNKNOWN")
    public static final BookingStatus UNKNOWN = new BookingStatus("UNKNOWN", 6);

    private static final /* synthetic */ BookingStatus[] $values() {
        return new BookingStatus[]{BOOKED, CANCELLED, SAVED, PENDING, UNBOOKED, PARTIALLY_FAILED, UNKNOWN};
    }

    static {
        BookingStatus[] bookingStatusArr$values = $values();
        $VALUES = bookingStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(bookingStatusArr$values);
    }

    private BookingStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BookingStatus> getEntries() {
        return $ENTRIES;
    }

    public static BookingStatus valueOf(String str) {
        return (BookingStatus) Enum.valueOf(BookingStatus.class, str);
    }

    public static BookingStatus[] values() {
        return (BookingStatus[]) $VALUES.clone();
    }
}
