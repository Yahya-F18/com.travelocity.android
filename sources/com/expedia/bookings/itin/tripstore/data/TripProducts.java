package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripProducts.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "CAR", "LX", "RAIL", "CRUISE", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripProducts {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripProducts[] $VALUES;
    public static final TripProducts HOTEL = new TripProducts("HOTEL", 0);
    public static final TripProducts FLIGHT = new TripProducts(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 1);
    public static final TripProducts CAR = new TripProducts("CAR", 2);

    /* renamed from: LX */
    public static final TripProducts f48576LX = new TripProducts("LX", 3);
    public static final TripProducts RAIL = new TripProducts("RAIL", 4);
    public static final TripProducts CRUISE = new TripProducts("CRUISE", 5);

    private static final /* synthetic */ TripProducts[] $values() {
        return new TripProducts[]{HOTEL, FLIGHT, CAR, f48576LX, RAIL, CRUISE};
    }

    static {
        TripProducts[] tripProductsArr$values = $values();
        $VALUES = tripProductsArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripProductsArr$values);
    }

    private TripProducts(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripProducts> getEntries() {
        return $ENTRIES;
    }

    public static TripProducts valueOf(String str) {
        return (TripProducts) Enum.valueOf(TripProducts.class, str);
    }

    public static TripProducts[] values() {
        return (TripProducts[]) $VALUES.clone();
    }
}
