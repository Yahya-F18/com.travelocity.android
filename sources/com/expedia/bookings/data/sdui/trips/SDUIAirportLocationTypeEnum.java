package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "UNSPECIFIED", "AIRPORT", "METROCODE", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIAirportLocationTypeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIAirportLocationTypeEnum[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final String rawValue;
    public static final SDUIAirportLocationTypeEnum UNSPECIFIED = new SDUIAirportLocationTypeEnum("UNSPECIFIED", 0, "UNSPECIFIED");
    public static final SDUIAirportLocationTypeEnum AIRPORT = new SDUIAirportLocationTypeEnum("AIRPORT", 1, "AIRPORT");
    public static final SDUIAirportLocationTypeEnum METROCODE = new SDUIAirportLocationTypeEnum("METROCODE", 2, "METROCODE");
    public static final SDUIAirportLocationTypeEnum UNKNOWN__ = new SDUIAirportLocationTypeEnum("UNKNOWN__", 3, "UNKNOWN__");

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum$Companion;", "", "<init>", "()V", "safeValueOf", "Lcom/expedia/bookings/data/sdui/trips/SDUIAirportLocationTypeEnum;", "rawValue", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SDUIAirportLocationTypeEnum safeValueOf(String rawValue) {
            for (SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum : SDUIAirportLocationTypeEnum.values()) {
                if (Intrinsics.m123810e(sDUIAirportLocationTypeEnum.getRawValue(), rawValue)) {
                    return sDUIAirportLocationTypeEnum;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SDUIAirportLocationTypeEnum[] $values() {
        return new SDUIAirportLocationTypeEnum[]{UNSPECIFIED, AIRPORT, METROCODE, UNKNOWN__};
    }

    static {
        SDUIAirportLocationTypeEnum[] sDUIAirportLocationTypeEnumArr$values = $values();
        $VALUES = sDUIAirportLocationTypeEnumArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIAirportLocationTypeEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private SDUIAirportLocationTypeEnum(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<SDUIAirportLocationTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static SDUIAirportLocationTypeEnum valueOf(String str) {
        return (SDUIAirportLocationTypeEnum) Enum.valueOf(SDUIAirportLocationTypeEnum.class, str);
    }

    public static SDUIAirportLocationTypeEnum[] values() {
        return (SDUIAirportLocationTypeEnum[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
