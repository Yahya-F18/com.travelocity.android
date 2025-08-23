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
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ONE_WAY", "ROUND_TRIP", "MULTI_DESTINATION", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIFlightsTripTypeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUIFlightsTripTypeEnum[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String rawValue;
    public static final SDUIFlightsTripTypeEnum ONE_WAY = new SDUIFlightsTripTypeEnum("ONE_WAY", 0, "ONE_WAY");
    public static final SDUIFlightsTripTypeEnum ROUND_TRIP = new SDUIFlightsTripTypeEnum("ROUND_TRIP", 1, "ROUND_TRIP");
    public static final SDUIFlightsTripTypeEnum MULTI_DESTINATION = new SDUIFlightsTripTypeEnum("MULTI_DESTINATION", 2, "MULTI_DESTINATION");
    public static final SDUIFlightsTripTypeEnum UNKNOWN__ = new SDUIFlightsTripTypeEnum("UNKNOWN__", 3, "UNKNOWN__");

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum$Companion;", "", "<init>", "()V", "safeValueOf", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsTripTypeEnum;", "rawValue", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SDUIFlightsTripTypeEnum safeValueOf(@NotNull String rawValue) {
            SDUIFlightsTripTypeEnum sDUIFlightsTripTypeEnum;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            SDUIFlightsTripTypeEnum[] sDUIFlightsTripTypeEnumArrValues = SDUIFlightsTripTypeEnum.values();
            int length = sDUIFlightsTripTypeEnumArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    sDUIFlightsTripTypeEnum = null;
                    break;
                }
                sDUIFlightsTripTypeEnum = sDUIFlightsTripTypeEnumArrValues[i14];
                if (Intrinsics.m123810e(sDUIFlightsTripTypeEnum.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return sDUIFlightsTripTypeEnum == null ? SDUIFlightsTripTypeEnum.UNKNOWN__ : sDUIFlightsTripTypeEnum;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SDUIFlightsTripTypeEnum[] $values() {
        return new SDUIFlightsTripTypeEnum[]{ONE_WAY, ROUND_TRIP, MULTI_DESTINATION, UNKNOWN__};
    }

    static {
        SDUIFlightsTripTypeEnum[] sDUIFlightsTripTypeEnumArr$values = $values();
        $VALUES = sDUIFlightsTripTypeEnumArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUIFlightsTripTypeEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private SDUIFlightsTripTypeEnum(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<SDUIFlightsTripTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static SDUIFlightsTripTypeEnum valueOf(String str) {
        return (SDUIFlightsTripTypeEnum) Enum.valueOf(SDUIFlightsTripTypeEnum.class, str);
    }

    public static SDUIFlightsTripTypeEnum[] values() {
        return (SDUIFlightsTripTypeEnum[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
