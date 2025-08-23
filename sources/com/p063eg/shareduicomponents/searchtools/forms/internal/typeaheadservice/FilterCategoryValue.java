package com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/FilterCategoryValue;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "POPULAR_FILTER", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class FilterCategoryValue {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FilterCategoryValue[] $VALUES;
    public static final FilterCategoryValue POPULAR_FILTER = new FilterCategoryValue("POPULAR_FILTER", 0, "popular_group");

    @NotNull
    private final String id;

    private static final /* synthetic */ FilterCategoryValue[] $values() {
        return new FilterCategoryValue[]{POPULAR_FILTER};
    }

    static {
        FilterCategoryValue[] filterCategoryValueArr$values = $values();
        $VALUES = filterCategoryValueArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(filterCategoryValueArr$values);
    }

    private FilterCategoryValue(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<FilterCategoryValue> getEntries() {
        return $ENTRIES;
    }

    public static FilterCategoryValue valueOf(String str) {
        return (FilterCategoryValue) Enum.valueOf(FilterCategoryValue.class, str);
    }

    public static FilterCategoryValue[] values() {
        return (FilterCategoryValue[]) $VALUES.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
