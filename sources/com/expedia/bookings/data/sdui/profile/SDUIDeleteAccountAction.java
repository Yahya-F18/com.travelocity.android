package com.expedia.bookings.data.sdui.profile;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIDeleteAccountAction;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "actionContext", "", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)V", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getActionContext", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIDeleteAccountAction implements SDUIAction {
    private final String actionContext;
    private final SDUIAnalytics analytics;

    public SDUIDeleteAccountAction(SDUIAnalytics sDUIAnalytics, String str) {
        this.analytics = sDUIAnalytics;
        this.actionContext = str;
    }

    public static /* synthetic */ SDUIDeleteAccountAction copy$default(SDUIDeleteAccountAction sDUIDeleteAccountAction, SDUIAnalytics sDUIAnalytics, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIAnalytics = sDUIDeleteAccountAction.analytics;
        }
        if ((i14 & 2) != 0) {
            str = sDUIDeleteAccountAction.actionContext;
        }
        return sDUIDeleteAccountAction.copy(sDUIAnalytics, str);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component2, reason: from getter */
    public final String getActionContext() {
        return this.actionContext;
    }

    @NotNull
    public final SDUIDeleteAccountAction copy(SDUIAnalytics analytics, String actionContext) {
        return new SDUIDeleteAccountAction(analytics, actionContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIDeleteAccountAction)) {
            return false;
        }
        SDUIDeleteAccountAction sDUIDeleteAccountAction = (SDUIDeleteAccountAction) other;
        return Intrinsics.m123810e(this.analytics, sDUIDeleteAccountAction.analytics) && Intrinsics.m123810e(this.actionContext, sDUIDeleteAccountAction.actionContext);
    }

    public final String getActionContext() {
        return this.actionContext;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIAction
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public int hashCode() {
        SDUIAnalytics sDUIAnalytics = this.analytics;
        int iHashCode = (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode()) * 31;
        String str = this.actionContext;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIDeleteAccountAction(analytics=" + this.analytics + ", actionContext=" + this.actionContext + ")";
    }

    public /* synthetic */ SDUIDeleteAccountAction(SDUIAnalytics sDUIAnalytics, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUIAnalytics, (i14 & 2) != 0 ? null : str);
    }
}
