package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "", "id", "", "value", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "analytics", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "default", "", "fireTrackingOnFiltersApplied", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;ZZ)V", "getId", "()Ljava/lang/String;", "getValue", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "getAnalytics", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "getDefault", "()Z", "getFireTrackingOnFiltersApplied", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SelectedOptionDetails {
    public static final int $stable = 8;
    private final FilterAnalytics analytics;
    private final boolean default;
    private final boolean fireTrackingOnFiltersApplied;

    @NotNull
    private final String id;

    @NotNull
    private final OptionValue value;

    public SelectedOptionDetails(@NotNull String id4, @NotNull OptionValue value, FilterAnalytics filterAnalytics, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        this.id = id4;
        this.value = value;
        this.analytics = filterAnalytics;
        this.default = z14;
        this.fireTrackingOnFiltersApplied = z15;
    }

    public static /* synthetic */ SelectedOptionDetails copy$default(SelectedOptionDetails selectedOptionDetails, String str, OptionValue optionValue, FilterAnalytics filterAnalytics, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = selectedOptionDetails.id;
        }
        if ((i14 & 2) != 0) {
            optionValue = selectedOptionDetails.value;
        }
        if ((i14 & 4) != 0) {
            filterAnalytics = selectedOptionDetails.analytics;
        }
        if ((i14 & 8) != 0) {
            z14 = selectedOptionDetails.default;
        }
        if ((i14 & 16) != 0) {
            z15 = selectedOptionDetails.fireTrackingOnFiltersApplied;
        }
        boolean z16 = z15;
        FilterAnalytics filterAnalytics2 = filterAnalytics;
        return selectedOptionDetails.copy(str, optionValue, filterAnalytics2, z14, z16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final OptionValue getValue() {
        return this.value;
    }

    /* renamed from: component3, reason: from getter */
    public final FilterAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getDefault() {
        return this.default;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getFireTrackingOnFiltersApplied() {
        return this.fireTrackingOnFiltersApplied;
    }

    @NotNull
    public final SelectedOptionDetails copy(@NotNull String id4, @NotNull OptionValue value, FilterAnalytics analytics, boolean z14, boolean fireTrackingOnFiltersApplied) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        return new SelectedOptionDetails(id4, value, analytics, z14, fireTrackingOnFiltersApplied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedOptionDetails)) {
            return false;
        }
        SelectedOptionDetails selectedOptionDetails = (SelectedOptionDetails) other;
        return Intrinsics.m123810e(this.id, selectedOptionDetails.id) && Intrinsics.m123810e(this.value, selectedOptionDetails.value) && Intrinsics.m123810e(this.analytics, selectedOptionDetails.analytics) && this.default == selectedOptionDetails.default && this.fireTrackingOnFiltersApplied == selectedOptionDetails.fireTrackingOnFiltersApplied;
    }

    public final FilterAnalytics getAnalytics() {
        return this.analytics;
    }

    public final boolean getDefault() {
        return this.default;
    }

    public final boolean getFireTrackingOnFiltersApplied() {
        return this.fireTrackingOnFiltersApplied;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final OptionValue getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.value.hashCode()) * 31;
        FilterAnalytics filterAnalytics = this.analytics;
        return ((((iHashCode + (filterAnalytics == null ? 0 : filterAnalytics.hashCode())) * 31) + Boolean.hashCode(this.default)) * 31) + Boolean.hashCode(this.fireTrackingOnFiltersApplied);
    }

    @NotNull
    public String toString() {
        return "SelectedOptionDetails(id=" + this.id + ", value=" + this.value + ", analytics=" + this.analytics + ", default=" + this.default + ", fireTrackingOnFiltersApplied=" + this.fireTrackingOnFiltersApplied + ")";
    }

    public /* synthetic */ SelectedOptionDetails(String str, OptionValue optionValue, FilterAnalytics filterAnalytics, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, optionValue, (i14 & 4) != 0 ? null : filterAnalytics, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? false : z15);
    }
}
