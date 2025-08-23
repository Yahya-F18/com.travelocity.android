package com.expedia.p125lx.infosite.reviews.filter;

import com.expedia.bookings.analytics.ClickAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.OptionValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsCompositeFilterAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/lx/infosite/reviews/filter/LXReviewOptionValue;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionValue;", "id", "", "value", "analytics", "Lcom/expedia/bookings/analytics/ClickAnalytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/analytics/ClickAnalytics;)V", "getId", "()Ljava/lang/String;", "getValue", "getAnalytics", "()Lcom/expedia/bookings/analytics/ClickAnalytics;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LXReviewOptionValue implements OptionValue {
    public static final int $stable = 8;

    @NotNull
    private final ClickAnalytics analytics;

    @NotNull
    private final String id;

    @NotNull
    private final String value;

    public LXReviewOptionValue(@NotNull String id4, @NotNull String value, @NotNull ClickAnalytics analytics) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.id = id4;
        this.value = value;
        this.analytics = analytics;
    }

    public static /* synthetic */ LXReviewOptionValue copy$default(LXReviewOptionValue lXReviewOptionValue, String str, String str2, ClickAnalytics clickAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXReviewOptionValue.id;
        }
        if ((i14 & 2) != 0) {
            str2 = lXReviewOptionValue.value;
        }
        if ((i14 & 4) != 0) {
            clickAnalytics = lXReviewOptionValue.analytics;
        }
        return lXReviewOptionValue.copy(str, str2, clickAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ClickAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final LXReviewOptionValue copy(@NotNull String id4, @NotNull String value, @NotNull ClickAnalytics analytics) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new LXReviewOptionValue(id4, value, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewOptionValue)) {
            return false;
        }
        LXReviewOptionValue lXReviewOptionValue = (LXReviewOptionValue) other;
        return Intrinsics.m123810e(this.id, lXReviewOptionValue.id) && Intrinsics.m123810e(this.value, lXReviewOptionValue.value) && Intrinsics.m123810e(this.analytics, lXReviewOptionValue.analytics);
    }

    @NotNull
    public final ClickAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.value.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "LXReviewOptionValue(id=" + this.id + ", value=" + this.value + ", analytics=" + this.analytics + ")";
    }
}
