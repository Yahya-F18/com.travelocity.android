package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;", "", "<init>", "(Ljava/lang/String;I)V", "COMPOSITE", "DROPDOWN", "MULTI_SELECT", "SINGLE_SELECT", "INPUT_TEXT", "RANGE", "BUTTON_MULTI_SELECT", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FilterType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FilterType[] $VALUES;
    public static final FilterType COMPOSITE = new FilterType("COMPOSITE", 0);
    public static final FilterType DROPDOWN = new FilterType("DROPDOWN", 1);
    public static final FilterType MULTI_SELECT = new FilterType("MULTI_SELECT", 2);
    public static final FilterType SINGLE_SELECT = new FilterType("SINGLE_SELECT", 3);
    public static final FilterType INPUT_TEXT = new FilterType("INPUT_TEXT", 4);
    public static final FilterType RANGE = new FilterType("RANGE", 5);
    public static final FilterType BUTTON_MULTI_SELECT = new FilterType("BUTTON_MULTI_SELECT", 6);

    private static final /* synthetic */ FilterType[] $values() {
        return new FilterType[]{COMPOSITE, DROPDOWN, MULTI_SELECT, SINGLE_SELECT, INPUT_TEXT, RANGE, BUTTON_MULTI_SELECT};
    }

    static {
        FilterType[] filterTypeArr$values = $values();
        $VALUES = filterTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(filterTypeArr$values);
    }

    private FilterType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<FilterType> getEntries() {
        return $ENTRIES;
    }

    public static FilterType valueOf(String str) {
        return (FilterType) Enum.valueOf(FilterType.class, str);
    }

    public static FilterType[] values() {
        return (FilterType[]) $VALUES.clone();
    }
}
