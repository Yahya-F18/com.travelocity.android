package com.expedia.hotels.searchresults.splitview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SheetDefaults.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/SheetValue;", "", "<init>", "(Ljava/lang/String;I)V", "Hidden", "Expanded", "HalfExpanded", "PartiallyExpanded", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SheetValue {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SheetValue[] $VALUES;
    public static final SheetValue Hidden = new SheetValue("Hidden", 0);
    public static final SheetValue Expanded = new SheetValue("Expanded", 1);
    public static final SheetValue HalfExpanded = new SheetValue("HalfExpanded", 2);
    public static final SheetValue PartiallyExpanded = new SheetValue("PartiallyExpanded", 3);

    private static final /* synthetic */ SheetValue[] $values() {
        return new SheetValue[]{Hidden, Expanded, HalfExpanded, PartiallyExpanded};
    }

    static {
        SheetValue[] sheetValueArr$values = $values();
        $VALUES = sheetValueArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sheetValueArr$values);
    }

    private SheetValue(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SheetValue> getEntries() {
        return $ENTRIES;
    }

    public static SheetValue valueOf(String str) {
        return (SheetValue) Enum.valueOf(SheetValue.class, str);
    }

    public static SheetValue[] values() {
        return (SheetValue[]) $VALUES.clone();
    }
}
