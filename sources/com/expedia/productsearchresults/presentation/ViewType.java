package com.expedia.productsearchresults.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductSearchResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ViewType;", "", "<init>", "(Ljava/lang/String;I)V", "SRP", "MAP", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ViewType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ViewType[] $VALUES;
    public static final ViewType SRP = new ViewType("SRP", 0);
    public static final ViewType MAP = new ViewType("MAP", 1);

    private static final /* synthetic */ ViewType[] $values() {
        return new ViewType[]{SRP, MAP};
    }

    static {
        ViewType[] viewTypeArr$values = $values();
        $VALUES = viewTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(viewTypeArr$values);
    }

    private ViewType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ViewType> getEntries() {
        return $ENTRIES;
    }

    public static ViewType valueOf(String str) {
        return (ViewType) Enum.valueOf(ViewType.class, str);
    }

    public static ViewType[] values() {
        return (ViewType[]) $VALUES.clone();
    }
}
