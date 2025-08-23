package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeepLinkMarketingConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/utils/MarketingPrefix;", "", "<init>", "(Ljava/lang/String;I)V", "AFF", "Brand", "EML", "ICM", "MDP", "OLA", "SEM", "SEO", "SER", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MarketingPrefix {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketingPrefix[] $VALUES;
    public static final MarketingPrefix AFF = new MarketingPrefix("AFF", 0);
    public static final MarketingPrefix Brand = new MarketingPrefix("Brand", 1);
    public static final MarketingPrefix EML = new MarketingPrefix("EML", 2);
    public static final MarketingPrefix ICM = new MarketingPrefix("ICM", 3);
    public static final MarketingPrefix MDP = new MarketingPrefix("MDP", 4);
    public static final MarketingPrefix OLA = new MarketingPrefix("OLA", 5);
    public static final MarketingPrefix SEM = new MarketingPrefix("SEM", 6);
    public static final MarketingPrefix SEO = new MarketingPrefix("SEO", 7);
    public static final MarketingPrefix SER = new MarketingPrefix("SER", 8);

    private static final /* synthetic */ MarketingPrefix[] $values() {
        return new MarketingPrefix[]{AFF, Brand, EML, ICM, MDP, OLA, SEM, SEO, SER};
    }

    static {
        MarketingPrefix[] marketingPrefixArr$values = $values();
        $VALUES = marketingPrefixArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(marketingPrefixArr$values);
    }

    private MarketingPrefix(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<MarketingPrefix> getEntries() {
        return $ENTRIES;
    }

    public static MarketingPrefix valueOf(String str) {
        return (MarketingPrefix) Enum.valueOf(MarketingPrefix.class, str);
    }

    public static MarketingPrefix[] values() {
        return (MarketingPrefix[]) $VALUES.clone();
    }
}
