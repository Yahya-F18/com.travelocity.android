package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "", "type", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;", "title", "", "action", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;", "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;)V", "getType", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;", "setType", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterType;)V", "getTitle", "()Ljava/lang/String;", "getAction", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class FilterOptions {
    public static final int $stable = 8;
    private final FilterAction action;

    @NotNull
    private final String title;

    @NotNull
    private FilterType type;

    public FilterOptions(@NotNull FilterType type, @NotNull String title, FilterAction filterAction) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.title = title;
        this.action = filterAction;
    }

    public FilterAction getAction() {
        return this.action;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public final FilterType getType() {
        return this.type;
    }

    public final void setType(@NotNull FilterType filterType) {
        Intrinsics.checkNotNullParameter(filterType, "<set-?>");
        this.type = filterType;
    }

    public /* synthetic */ FilterOptions(FilterType filterType, String str, FilterAction filterAction, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(filterType, str, (i14 & 4) != 0 ? null : filterAction);
    }
}
