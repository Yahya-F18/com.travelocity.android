package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/LodgingType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "CONVENTIONAL_LODGING", "SINGLE_UNIT_VR", "MULTI_UNIT_VR", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LodgingType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LodgingType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String rawValue;
    public static final LodgingType CONVENTIONAL_LODGING = new LodgingType("CONVENTIONAL_LODGING", 0, "CONVENTIONAL_LODGING");
    public static final LodgingType SINGLE_UNIT_VR = new LodgingType("SINGLE_UNIT_VR", 1, "SINGLE_UNIT_VR");
    public static final LodgingType MULTI_UNIT_VR = new LodgingType("MULTI_UNIT_VR", 2, "MULTI_UNIT_VR");
    public static final LodgingType UNKNOWN__ = new LodgingType("UNKNOWN__", 3, "UNKNOWN__");

    /* compiled from: LodgingType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/LodgingType$Companion;", "", "<init>", "()V", "safeValueOf", "Lcom/expedia/bookings/data/LodgingType;", "rawValue", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LodgingType safeValueOf(@NotNull String rawValue) {
            LodgingType lodgingType;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            LodgingType[] lodgingTypeArrValues = LodgingType.values();
            int length = lodgingTypeArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    lodgingType = null;
                    break;
                }
                lodgingType = lodgingTypeArrValues[i14];
                if (Intrinsics.m123810e(lodgingType.getRawValue(), rawValue)) {
                    break;
                }
                i14++;
            }
            return lodgingType == null ? LodgingType.UNKNOWN__ : lodgingType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ LodgingType[] $values() {
        return new LodgingType[]{CONVENTIONAL_LODGING, SINGLE_UNIT_VR, MULTI_UNIT_VR, UNKNOWN__};
    }

    static {
        LodgingType[] lodgingTypeArr$values = $values();
        $VALUES = lodgingTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(lodgingTypeArr$values);
        INSTANCE = new Companion(null);
    }

    private LodgingType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<LodgingType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    @NotNull
    public static final LodgingType safeValueOf(@NotNull String str) {
        return INSTANCE.safeValueOf(str);
    }

    public static LodgingType valueOf(String str) {
        return (LodgingType) Enum.valueOf(LodgingType.class, str);
    }

    public static LodgingType[] values() {
        return (LodgingType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
