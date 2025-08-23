package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositeFilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "", PillElement.JSON_PROPERTY_LABEL, "", "sizeSmall", "", "filterAnalytics", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "<init>", "(Ljava/lang/String;ZLcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;)V", "getLabel", "()Ljava/lang/String;", "getSizeSmall", "()Z", "getFilterAnalytics", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ButtonDetails {
    public static final int $stable = 0;
    private final FilterAnalytics filterAnalytics;
    private final String label;
    private final boolean sizeSmall;

    public ButtonDetails() {
        this(null, false, null, 7, null);
    }

    public static /* synthetic */ ButtonDetails copy$default(ButtonDetails buttonDetails, String str, boolean z14, FilterAnalytics filterAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = buttonDetails.label;
        }
        if ((i14 & 2) != 0) {
            z14 = buttonDetails.sizeSmall;
        }
        if ((i14 & 4) != 0) {
            filterAnalytics = buttonDetails.filterAnalytics;
        }
        return buttonDetails.copy(str, z14, filterAnalytics);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSizeSmall() {
        return this.sizeSmall;
    }

    /* renamed from: component3, reason: from getter */
    public final FilterAnalytics getFilterAnalytics() {
        return this.filterAnalytics;
    }

    @NotNull
    public final ButtonDetails copy(String label, boolean sizeSmall, FilterAnalytics filterAnalytics) {
        return new ButtonDetails(label, sizeSmall, filterAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonDetails)) {
            return false;
        }
        ButtonDetails buttonDetails = (ButtonDetails) other;
        return Intrinsics.m123810e(this.label, buttonDetails.label) && this.sizeSmall == buttonDetails.sizeSmall && Intrinsics.m123810e(this.filterAnalytics, buttonDetails.filterAnalytics);
    }

    public final FilterAnalytics getFilterAnalytics() {
        return this.filterAnalytics;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getSizeSmall() {
        return this.sizeSmall;
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.sizeSmall)) * 31;
        FilterAnalytics filterAnalytics = this.filterAnalytics;
        return iHashCode + (filterAnalytics != null ? filterAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ButtonDetails(label=" + this.label + ", sizeSmall=" + this.sizeSmall + ", filterAnalytics=" + this.filterAnalytics + ")";
    }

    public ButtonDetails(String str, boolean z14, FilterAnalytics filterAnalytics) {
        this.label = str;
        this.sizeSmall = z14;
        this.filterAnalytics = filterAnalytics;
    }

    public /* synthetic */ ButtonDetails(String str, boolean z14, FilterAnalytics filterAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : filterAnalytics);
    }
}
