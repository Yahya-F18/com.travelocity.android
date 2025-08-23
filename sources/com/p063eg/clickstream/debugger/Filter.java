package com.p063eg.clickstream.debugger;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Filter.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/debugger/Filter;", "", "title", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "ALL", "PASSED", "FAILED", "EXPOSURES", "clickstream-debugger_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class Filter {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Filter[] $VALUES;

    @NotNull
    private final String title;
    public static final Filter ALL = new Filter("ALL", 0, "All");
    public static final Filter PASSED = new Filter("PASSED", 1, "Passed");
    public static final Filter FAILED = new Filter("FAILED", 2, "Failed");
    public static final Filter EXPOSURES = new Filter("EXPOSURES", 3, "Exposures");

    private static final /* synthetic */ Filter[] $values() {
        return new Filter[]{ALL, PASSED, FAILED, EXPOSURES};
    }

    static {
        Filter[] filterArr$values = $values();
        $VALUES = filterArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(filterArr$values);
    }

    private Filter(String str, int i14, String str2) {
        this.title = str2;
    }

    @NotNull
    public static EnumEntries<Filter> getEntries() {
        return $ENTRIES;
    }

    public static Filter valueOf(String str) {
        return (Filter) Enum.valueOf(Filter.class, str);
    }

    public static Filter[] values() {
        return (Filter[]) $VALUES.clone();
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }
}
