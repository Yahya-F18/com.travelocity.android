package com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItemType;", "", "<init>", "(Ljava/lang/String;I)V", "MAP", "COMPARE", "COMPARE_SELECT", "COMPARE_UNSELECT", "SHARE", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final class ThreeDotsMenuItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ThreeDotsMenuItemType[] $VALUES;
    public static final ThreeDotsMenuItemType MAP = new ThreeDotsMenuItemType("MAP", 0);
    public static final ThreeDotsMenuItemType COMPARE = new ThreeDotsMenuItemType("COMPARE", 1);
    public static final ThreeDotsMenuItemType COMPARE_SELECT = new ThreeDotsMenuItemType("COMPARE_SELECT", 2);
    public static final ThreeDotsMenuItemType COMPARE_UNSELECT = new ThreeDotsMenuItemType("COMPARE_UNSELECT", 3);
    public static final ThreeDotsMenuItemType SHARE = new ThreeDotsMenuItemType("SHARE", 4);

    private static final /* synthetic */ ThreeDotsMenuItemType[] $values() {
        return new ThreeDotsMenuItemType[]{MAP, COMPARE, COMPARE_SELECT, COMPARE_UNSELECT, SHARE};
    }

    static {
        ThreeDotsMenuItemType[] threeDotsMenuItemTypeArr$values = $values();
        $VALUES = threeDotsMenuItemTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(threeDotsMenuItemTypeArr$values);
    }

    private ThreeDotsMenuItemType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ThreeDotsMenuItemType> getEntries() {
        return $ENTRIES;
    }

    public static ThreeDotsMenuItemType valueOf(String str) {
        return (ThreeDotsMenuItemType) Enum.valueOf(ThreeDotsMenuItemType.class, str);
    }

    public static ThreeDotsMenuItemType[] values() {
        return (ThreeDotsMenuItemType[]) $VALUES.clone();
    }
}
