package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIPrimaryButtonAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPrimaryButtonAction;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "onClick", "Lkotlin/Function0;", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;)V", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIPrimaryButtonAction implements SDUIAction {
    private final SDUIAnalytics analytics;

    @NotNull
    private final Function0<Unit> onClick;

    public SDUIPrimaryButtonAction(@NotNull Function0<Unit> onClick, SDUIAnalytics sDUIAnalytics) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
        this.analytics = sDUIAnalytics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIPrimaryButtonAction copy$default(SDUIPrimaryButtonAction sDUIPrimaryButtonAction, Function0 function0, SDUIAnalytics sDUIAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function0 = sDUIPrimaryButtonAction.onClick;
        }
        if ((i14 & 2) != 0) {
            sDUIAnalytics = sDUIPrimaryButtonAction.analytics;
        }
        return sDUIPrimaryButtonAction.copy(function0, sDUIAnalytics);
    }

    @NotNull
    public final Function0<Unit> component1() {
        return this.onClick;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final SDUIPrimaryButtonAction copy(@NotNull Function0<Unit> onClick, SDUIAnalytics analytics) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new SDUIPrimaryButtonAction(onClick, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIPrimaryButtonAction)) {
            return false;
        }
        SDUIPrimaryButtonAction sDUIPrimaryButtonAction = (SDUIPrimaryButtonAction) other;
        return Intrinsics.m123810e(this.onClick, sDUIPrimaryButtonAction.onClick) && Intrinsics.m123810e(this.analytics, sDUIPrimaryButtonAction.analytics);
    }

    @Override // com.expedia.bookings.data.sdui.SDUIAction
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public int hashCode() {
        int iHashCode = this.onClick.hashCode() * 31;
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUIPrimaryButtonAction(onClick=" + this.onClick + ", analytics=" + this.analytics + ")";
    }
}
