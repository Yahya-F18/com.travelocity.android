package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FilterAnalytics {
    public static final int $stable = 0;

    @NotNull
    private final String linkName;

    @NotNull
    private final String referrerId;

    public FilterAnalytics(@NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        this.linkName = linkName;
        this.referrerId = referrerId;
    }

    public static /* synthetic */ FilterAnalytics copy$default(FilterAnalytics filterAnalytics, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = filterAnalytics.linkName;
        }
        if ((i14 & 2) != 0) {
            str2 = filterAnalytics.referrerId;
        }
        return filterAnalytics.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    public final FilterAnalytics copy(@NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        return new FilterAnalytics(linkName, referrerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterAnalytics)) {
            return false;
        }
        FilterAnalytics filterAnalytics = (FilterAnalytics) other;
        return Intrinsics.m123810e(this.linkName, filterAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, filterAnalytics.referrerId);
    }

    @NotNull
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
    }

    @NotNull
    public String toString() {
        return "FilterAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
    }
}
