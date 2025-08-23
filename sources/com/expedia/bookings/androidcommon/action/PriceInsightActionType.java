package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceInsightAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/PriceInsightActionType;", "", "<init>", "(Ljava/lang/String;I)V", "CARD_SWIPED", "CARD_LOADED", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PriceInsightActionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PriceInsightActionType[] $VALUES;
    public static final PriceInsightActionType CARD_SWIPED = new PriceInsightActionType("CARD_SWIPED", 0);
    public static final PriceInsightActionType CARD_LOADED = new PriceInsightActionType("CARD_LOADED", 1);

    private static final /* synthetic */ PriceInsightActionType[] $values() {
        return new PriceInsightActionType[]{CARD_SWIPED, CARD_LOADED};
    }

    static {
        PriceInsightActionType[] priceInsightActionTypeArr$values = $values();
        $VALUES = priceInsightActionTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(priceInsightActionTypeArr$values);
    }

    private PriceInsightActionType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PriceInsightActionType> getEntries() {
        return $ENTRIES;
    }

    public static PriceInsightActionType valueOf(String str) {
        return (PriceInsightActionType) Enum.valueOf(PriceInsightActionType.class, str);
    }

    public static PriceInsightActionType[] values() {
        return (PriceInsightActionType[]) $VALUES.clone();
    }
}
