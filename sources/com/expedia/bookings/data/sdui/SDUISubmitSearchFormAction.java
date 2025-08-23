package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.search.SDUISearchInputs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchActions.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUISubmitSearchFormAction;", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "fixedInputs", "Lcom/expedia/bookings/data/sdui/search/SDUISearchInputs;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Lcom/expedia/bookings/data/sdui/search/SDUISearchInputs;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getFixedInputs", "()Lcom/expedia/bookings/data/sdui/search/SDUISearchInputs;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUISubmitSearchFormAction implements SDUISearchFormAction {
    private final SDUIAnalytics analytics;

    @NotNull
    private final SDUISearchInputs fixedInputs;

    public SDUISubmitSearchFormAction(@NotNull SDUISearchInputs fixedInputs, SDUIAnalytics sDUIAnalytics) {
        Intrinsics.checkNotNullParameter(fixedInputs, "fixedInputs");
        this.fixedInputs = fixedInputs;
        this.analytics = sDUIAnalytics;
    }

    public static /* synthetic */ SDUISubmitSearchFormAction copy$default(SDUISubmitSearchFormAction sDUISubmitSearchFormAction, SDUISearchInputs sDUISearchInputs, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUISearchInputs = sDUISubmitSearchFormAction.fixedInputs;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = sDUISubmitSearchFormAction.analytics;
        }
        return sDUISubmitSearchFormAction.copy(sDUISearchInputs, sDUIAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUISearchInputs getFixedInputs() {
        return this.fixedInputs;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUISubmitSearchFormAction copy(@NotNull SDUISearchInputs fixedInputs, SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(fixedInputs, "fixedInputs");
        return new SDUISubmitSearchFormAction(fixedInputs, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISubmitSearchFormAction)) {
            return false;
        }
        SDUISubmitSearchFormAction sDUISubmitSearchFormAction = (SDUISubmitSearchFormAction) other;
        return Intrinsics.m123810e(this.fixedInputs, sDUISubmitSearchFormAction.fixedInputs) && Intrinsics.m123810e(this.analytics, sDUISubmitSearchFormAction.analytics);
    }

    @Override // com.expedia.bookings.data.sdui.SDUIAction
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUISearchInputs getFixedInputs() {
        return this.fixedInputs;
    }

    public int hashCode() {
        int iHashCode = this.fixedInputs.hashCode() * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUISubmitSearchFormAction(fixedInputs=" + this.fixedInputs + ", analytics=" + this.analytics + ")";
    }
}
