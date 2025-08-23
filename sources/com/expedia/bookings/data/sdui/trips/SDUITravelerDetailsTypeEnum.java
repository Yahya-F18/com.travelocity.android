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
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ADULT", "CHILD", "INFANT_IN_LAP", "INFANT_IN_SEAT", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITravelerDetailsTypeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SDUITravelerDetailsTypeEnum[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String rawValue;
    public static final SDUITravelerDetailsTypeEnum ADULT = new SDUITravelerDetailsTypeEnum("ADULT", 0, "ADULT");
    public static final SDUITravelerDetailsTypeEnum CHILD = new SDUITravelerDetailsTypeEnum("CHILD", 1, "CHILD");
    public static final SDUITravelerDetailsTypeEnum INFANT_IN_LAP = new SDUITravelerDetailsTypeEnum("INFANT_IN_LAP", 2, "INFANT_IN_LAP");
    public static final SDUITravelerDetailsTypeEnum INFANT_IN_SEAT = new SDUITravelerDetailsTypeEnum("INFANT_IN_SEAT", 3, "INFANT_IN_SEAT");
    public static final SDUITravelerDetailsTypeEnum UNKNOWN__ = new SDUITravelerDetailsTypeEnum("UNKNOWN__", 4, "UNKNOWN__");

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum$Companion;", "", "<init>", "()V", "safeValueOf", "Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;", "rawValue", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SDUITravelerDetailsTypeEnum safeValueOf(@NotNull String rawValue) {
            SDUITravelerDetailsTypeEnum sDUITravelerDetailsTypeEnum;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            SDUITravelerDetailsTypeEnum[] sDUITravelerDetailsTypeEnumArrValues = SDUITravelerDetailsTypeEnum.values();
            int length = sDUITravelerDetailsTypeEnumArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    sDUITravelerDetailsTypeEnum = null;
                    break;
                }
                sDUITravelerDetailsTypeEnum = sDUITravelerDetailsTypeEnumArrValues[i14];
                if (Intrinsics.m123810e(sDUITravelerDetailsTypeEnum.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return sDUITravelerDetailsTypeEnum == null ? SDUITravelerDetailsTypeEnum.UNKNOWN__ : sDUITravelerDetailsTypeEnum;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SDUITravelerDetailsTypeEnum[] $values() {
        return new SDUITravelerDetailsTypeEnum[]{ADULT, CHILD, INFANT_IN_LAP, INFANT_IN_SEAT, UNKNOWN__};
    }

    static {
        SDUITravelerDetailsTypeEnum[] sDUITravelerDetailsTypeEnumArr$values = $values();
        $VALUES = sDUITravelerDetailsTypeEnumArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sDUITravelerDetailsTypeEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private SDUITravelerDetailsTypeEnum(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<SDUITravelerDetailsTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static SDUITravelerDetailsTypeEnum valueOf(String str) {
        return (SDUITravelerDetailsTypeEnum) Enum.valueOf(SDUITravelerDetailsTypeEnum.class, str);
    }

    public static SDUITravelerDetailsTypeEnum[] values() {
        return (SDUITravelerDetailsTypeEnum[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
