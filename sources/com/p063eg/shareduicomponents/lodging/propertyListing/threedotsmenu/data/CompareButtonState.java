package com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ThreeDotsMenu.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/CompareButtonState;", "", "<init>", "(Ljava/lang/String;I)V", "SELECTED", "UNSELECTED", "COMPARE", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes19.dex */
public final class CompareButtonState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CompareButtonState[] $VALUES;
    public static final CompareButtonState SELECTED = new CompareButtonState("SELECTED", 0);
    public static final CompareButtonState UNSELECTED = new CompareButtonState("UNSELECTED", 1);
    public static final CompareButtonState COMPARE = new CompareButtonState("COMPARE", 2);

    private static final /* synthetic */ CompareButtonState[] $values() {
        return new CompareButtonState[]{SELECTED, UNSELECTED, COMPARE};
    }

    static {
        CompareButtonState[] compareButtonStateArr$values = $values();
        $VALUES = compareButtonStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(compareButtonStateArr$values);
    }

    private CompareButtonState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CompareButtonState> getEntries() {
        return $ENTRIES;
    }

    public static CompareButtonState valueOf(String str) {
        return (CompareButtonState) Enum.valueOf(CompareButtonState.class, str);
    }

    public static CompareButtonState[] values() {
        return (CompareButtonState[]) $VALUES.clone();
    }
}
