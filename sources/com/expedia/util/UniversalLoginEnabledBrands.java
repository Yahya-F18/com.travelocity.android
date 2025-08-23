package com.expedia.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UniversalLoginFeatureFilter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/util/UniversalLoginEnabledBrands;", "", "<init>", "(Ljava/lang/String;I)V", "EXPEDIA", "VRBO", "HCOM", "HOMEAWAYBRANDS", "WOTIF", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UniversalLoginEnabledBrands {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UniversalLoginEnabledBrands[] $VALUES;
    public static final UniversalLoginEnabledBrands EXPEDIA = new UniversalLoginEnabledBrands("EXPEDIA", 0);
    public static final UniversalLoginEnabledBrands VRBO = new UniversalLoginEnabledBrands("VRBO", 1);
    public static final UniversalLoginEnabledBrands HCOM = new UniversalLoginEnabledBrands("HCOM", 2);
    public static final UniversalLoginEnabledBrands HOMEAWAYBRANDS = new UniversalLoginEnabledBrands("HOMEAWAYBRANDS", 3);
    public static final UniversalLoginEnabledBrands WOTIF = new UniversalLoginEnabledBrands("WOTIF", 4);

    private static final /* synthetic */ UniversalLoginEnabledBrands[] $values() {
        return new UniversalLoginEnabledBrands[]{EXPEDIA, VRBO, HCOM, HOMEAWAYBRANDS, WOTIF};
    }

    static {
        UniversalLoginEnabledBrands[] universalLoginEnabledBrandsArr$values = $values();
        $VALUES = universalLoginEnabledBrandsArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(universalLoginEnabledBrandsArr$values);
    }

    private UniversalLoginEnabledBrands(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<UniversalLoginEnabledBrands> getEntries() {
        return $ENTRIES;
    }

    public static UniversalLoginEnabledBrands valueOf(String str) {
        return (UniversalLoginEnabledBrands) Enum.valueOf(UniversalLoginEnabledBrands.class, str);
    }

    public static UniversalLoginEnabledBrands[] values() {
        return (UniversalLoginEnabledBrands[]) $VALUES.clone();
    }
}
