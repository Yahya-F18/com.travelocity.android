package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeepLinkMarketingConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/utils/MarketingCodes;", "", "<init>", "(Ljava/lang/String;I)V", "AFFCID", "BRANDCID", "EMLCID", "ICMCID", "MDPCID", "OLACID", "SEMCID", "SEOCID", "SERCID", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MarketingCodes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketingCodes[] $VALUES;
    public static final MarketingCodes AFFCID = new MarketingCodes("AFFCID", 0);
    public static final MarketingCodes BRANDCID = new MarketingCodes("BRANDCID", 1);
    public static final MarketingCodes EMLCID = new MarketingCodes("EMLCID", 2);
    public static final MarketingCodes ICMCID = new MarketingCodes("ICMCID", 3);
    public static final MarketingCodes MDPCID = new MarketingCodes("MDPCID", 4);
    public static final MarketingCodes OLACID = new MarketingCodes("OLACID", 5);
    public static final MarketingCodes SEMCID = new MarketingCodes("SEMCID", 6);
    public static final MarketingCodes SEOCID = new MarketingCodes("SEOCID", 7);
    public static final MarketingCodes SERCID = new MarketingCodes("SERCID", 8);

    private static final /* synthetic */ MarketingCodes[] $values() {
        return new MarketingCodes[]{AFFCID, BRANDCID, EMLCID, ICMCID, MDPCID, OLACID, SEMCID, SEOCID, SERCID};
    }

    static {
        MarketingCodes[] marketingCodesArr$values = $values();
        $VALUES = marketingCodesArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(marketingCodesArr$values);
    }

    private MarketingCodes(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<MarketingCodes> getEntries() {
        return $ENTRIES;
    }

    public static MarketingCodes valueOf(String str) {
        return (MarketingCodes) Enum.valueOf(MarketingCodes.class, str);
    }

    public static MarketingCodes[] values() {
        return (MarketingCodes[]) $VALUES.clone();
    }
}
