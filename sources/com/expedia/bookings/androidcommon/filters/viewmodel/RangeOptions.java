package com.expedia.bookings.androidcommon.filters.viewmodel;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RangeFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeOptions;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "id", "", "title", "minValue", "", "maxValue", "step", "labels", "", "filterOptions", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "analytics", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIILjava/util/Map;Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "getId", "()Ljava/lang/String;", "getTitle", "getMinValue", "()I", "getMaxValue", "getStep", "getLabels", "()Ljava/util/Map;", "getFilterOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "getAnalytics", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RangeOptions extends FilterOptions {
    public static final int $stable = 8;
    private final FilterAnalytics analytics;

    @NotNull
    private final Option filterOptions;

    @NotNull
    private final String id;

    @NotNull
    private final Map<Integer, String> labels;
    private final int maxValue;
    private final int minValue;
    private final int step;

    @NotNull
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeOptions(@NotNull String id4, @NotNull String title, int i14, int i15, int i16, @NotNull Map<Integer, String> labels, @NotNull Option filterOptions, FilterAnalytics filterAnalytics) {
        super(FilterType.RANGE, title, null, 4, null);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        this.id = id4;
        this.title = title;
        this.minValue = i14;
        this.maxValue = i15;
        this.step = i16;
        this.labels = labels;
        this.filterOptions = filterOptions;
        this.analytics = filterAnalytics;
    }

    public final FilterAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final Option getFilterOptions() {
        return this.filterOptions;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Map<Integer, String> getLabels() {
        return this.labels;
    }

    public final int getMaxValue() {
        return this.maxValue;
    }

    public final int getMinValue() {
        return this.minValue;
    }

    public final int getStep() {
        return this.step;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions
    @NotNull
    public String getTitle() {
        return this.title;
    }
}
