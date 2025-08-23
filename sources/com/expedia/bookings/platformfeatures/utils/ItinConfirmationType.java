package com.expedia.bookings.platformfeatures.utils;

import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinConfirmationType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "CAR", "LX", "BUNDLE", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinConfirmationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ItinConfirmationType[] $VALUES;
    public static final ItinConfirmationType HOTEL = new ItinConfirmationType("HOTEL", 0);
    public static final ItinConfirmationType FLIGHT = new ItinConfirmationType(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 1);
    public static final ItinConfirmationType CAR = new ItinConfirmationType("CAR", 2);

    /* renamed from: LX */
    public static final ItinConfirmationType f48941LX = new ItinConfirmationType("LX", 3);
    public static final ItinConfirmationType BUNDLE = new ItinConfirmationType("BUNDLE", 4);

    private static final /* synthetic */ ItinConfirmationType[] $values() {
        return new ItinConfirmationType[]{HOTEL, FLIGHT, CAR, f48941LX, BUNDLE};
    }

    static {
        ItinConfirmationType[] itinConfirmationTypeArr$values = $values();
        $VALUES = itinConfirmationTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(itinConfirmationTypeArr$values);
    }

    private ItinConfirmationType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ItinConfirmationType> getEntries() {
        return $ENTRIES;
    }

    public static ItinConfirmationType valueOf(String str) {
        return (ItinConfirmationType) Enum.valueOf(ItinConfirmationType.class, str);
    }

    public static ItinConfirmationType[] values() {
        return (ItinConfirmationType[]) $VALUES.clone();
    }
}
