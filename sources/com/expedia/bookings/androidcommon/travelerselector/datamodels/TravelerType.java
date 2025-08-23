package com.expedia.bookings.androidcommon.travelerselector.datamodels;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TravelerSelectorConfig.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ADULT", "CHILD", "INFANT", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TravelerType[] $VALUES;
    public static final TravelerType ADULT = new TravelerType("ADULT", 0, "Adult");
    public static final TravelerType CHILD = new TravelerType("CHILD", 1, "Child");
    public static final TravelerType INFANT = new TravelerType("INFANT", 2, "Infant");

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ TravelerType[] $values() {
        return new TravelerType[]{ADULT, CHILD, INFANT};
    }

    static {
        TravelerType[] travelerTypeArr$values = $values();
        $VALUES = travelerTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(travelerTypeArr$values);
    }

    private TravelerType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<TravelerType> getEntries() {
        return $ENTRIES;
    }

    public static TravelerType valueOf(String str) {
        return (TravelerType) Enum.valueOf(TravelerType.class, str);
    }

    public static TravelerType[] values() {
        return (TravelerType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
