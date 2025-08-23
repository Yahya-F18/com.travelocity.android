package com.expedia.bookings.data.trips;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinCancellationResponse.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/trips/CancellationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "STARTED", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "ERROR", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CancellationStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CancellationStatus[] $VALUES;
    public static final CancellationStatus STARTED = new CancellationStatus("STARTED", 0);
    public static final CancellationStatus SUCCESS = new CancellationStatus(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 1);
    public static final CancellationStatus ERROR = new CancellationStatus("ERROR", 2);

    private static final /* synthetic */ CancellationStatus[] $values() {
        return new CancellationStatus[]{STARTED, SUCCESS, ERROR};
    }

    static {
        CancellationStatus[] cancellationStatusArr$values = $values();
        $VALUES = cancellationStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(cancellationStatusArr$values);
    }

    private CancellationStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CancellationStatus> getEntries() {
        return $ENTRIES;
    }

    public static CancellationStatus valueOf(String str) {
        return (CancellationStatus) Enum.valueOf(CancellationStatus.class, str);
    }

    public static CancellationStatus[] values() {
        return (CancellationStatus[]) $VALUES.clone();
    }
}
