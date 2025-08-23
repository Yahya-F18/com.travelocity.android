package com.expedia.bookings.data.p075lx;

import com.expedia.bookings.analytics.ClickAnalytics;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXReviewsSortOption;", "", PillElement.JSON_PROPERTY_LABEL, "", "selected", "", "selectionId", "selectionValue", "analytics", "Lcom/expedia/bookings/analytics/ClickAnalytics;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/analytics/ClickAnalytics;)V", "getLabel", "()Ljava/lang/String;", "getSelected", "()Z", "getSelectionId", "getSelectionValue", "getAnalytics", "()Lcom/expedia/bookings/analytics/ClickAnalytics;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LXReviewsSortOption {

    @NotNull
    private final ClickAnalytics analytics;

    @NotNull
    private final String label;
    private final boolean selected;

    @NotNull
    private final String selectionId;

    @NotNull
    private final String selectionValue;

    public LXReviewsSortOption(@NotNull String label, boolean z14, @NotNull String selectionId, @NotNull String selectionValue, @NotNull ClickAnalytics analytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(selectionId, "selectionId");
        Intrinsics.checkNotNullParameter(selectionValue, "selectionValue");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.label = label;
        this.selected = z14;
        this.selectionId = selectionId;
        this.selectionValue = selectionValue;
        this.analytics = analytics;
    }

    public static /* synthetic */ LXReviewsSortOption copy$default(LXReviewsSortOption lXReviewsSortOption, String str, boolean z14, String str2, String str3, ClickAnalytics clickAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lXReviewsSortOption.label;
        }
        if ((i14 & 2) != 0) {
            z14 = lXReviewsSortOption.selected;
        }
        if ((i14 & 4) != 0) {
            str2 = lXReviewsSortOption.selectionId;
        }
        if ((i14 & 8) != 0) {
            str3 = lXReviewsSortOption.selectionValue;
        }
        if ((i14 & 16) != 0) {
            clickAnalytics = lXReviewsSortOption.analytics;
        }
        ClickAnalytics clickAnalytics2 = clickAnalytics;
        String str4 = str2;
        return lXReviewsSortOption.copy(str, z14, str4, str3, clickAnalytics2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSelectionId() {
        return this.selectionId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getSelectionValue() {
        return this.selectionValue;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final ClickAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final LXReviewsSortOption copy(@NotNull String label, boolean selected, @NotNull String selectionId, @NotNull String selectionValue, @NotNull ClickAnalytics analytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(selectionId, "selectionId");
        Intrinsics.checkNotNullParameter(selectionValue, "selectionValue");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new LXReviewsSortOption(label, selected, selectionId, selectionValue, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXReviewsSortOption)) {
            return false;
        }
        LXReviewsSortOption lXReviewsSortOption = (LXReviewsSortOption) other;
        return Intrinsics.m123810e(this.label, lXReviewsSortOption.label) && this.selected == lXReviewsSortOption.selected && Intrinsics.m123810e(this.selectionId, lXReviewsSortOption.selectionId) && Intrinsics.m123810e(this.selectionValue, lXReviewsSortOption.selectionValue) && Intrinsics.m123810e(this.analytics, lXReviewsSortOption.analytics);
    }

    @NotNull
    public final ClickAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getSelectionId() {
        return this.selectionId;
    }

    @NotNull
    public final String getSelectionValue() {
        return this.selectionValue;
    }

    public int hashCode() {
        return (((((((this.label.hashCode() * 31) + Boolean.hashCode(this.selected)) * 31) + this.selectionId.hashCode()) * 31) + this.selectionValue.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "LXReviewsSortOption(label=" + this.label + ", selected=" + this.selected + ", selectionId=" + this.selectionId + ", selectionValue=" + this.selectionValue + ", analytics=" + this.analytics + ")";
    }
}
