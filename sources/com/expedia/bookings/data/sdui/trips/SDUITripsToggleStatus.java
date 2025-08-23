package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUITripsToggleStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;", "", "<init>", "(Ljava/lang/String;I)V", Constants.AMENITY_STATE_DISABLED, "ENABLED", "UNKNOWN", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsToggleStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITripsToggleStatus[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SDUITripsToggleStatus DISABLED = new SDUITripsToggleStatus(Constants.AMENITY_STATE_DISABLED, 0);
    public static final SDUITripsToggleStatus ENABLED = new SDUITripsToggleStatus("ENABLED", 1);
    public static final SDUITripsToggleStatus UNKNOWN = new SDUITripsToggleStatus("UNKNOWN", 2);

    /* compiled from: SDUITripsToggleStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus$Companion;", "", "<init>", "()V", "fromString", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleStatus;", "value", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SDUITripsToggleStatus fromString(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (C41405k.m130398A(value, "ENABLED", true)) {
                return SDUITripsToggleStatus.ENABLED;
            }
            if (C41405k.m130398A(value, Constants.AMENITY_STATE_DISABLED, true)) {
                return SDUITripsToggleStatus.DISABLED;
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SDUITripsToggleStatus[] $values() {
        return new SDUITripsToggleStatus[]{DISABLED, ENABLED, UNKNOWN};
    }

    static {
        SDUITripsToggleStatus[] sDUITripsToggleStatusArr$values = $values();
        $VALUES = sDUITripsToggleStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITripsToggleStatusArr$values);
        INSTANCE = new Companion(null);
    }

    private SDUITripsToggleStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SDUITripsToggleStatus> getEntries() {
        return $ENTRIES;
    }

    public static SDUITripsToggleStatus valueOf(String str) {
        return (SDUITripsToggleStatus) Enum.valueOf(SDUITripsToggleStatus.class, str);
    }

    public static SDUITripsToggleStatus[] values() {
        return (SDUITripsToggleStatus[]) $VALUES.clone();
    }
}
