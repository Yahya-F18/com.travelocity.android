package com.expedia.bookings.data.sdui.profile;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIPassportAction;", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "actionContext", "", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)V", "getAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getActionContext", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIPassportAction implements SDUIAction {

    @NotNull
    private final String actionContext;
    private final SDUIAnalytics analytics;

    public SDUIPassportAction(SDUIAnalytics sDUIAnalytics, @NotNull String actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        this.analytics = sDUIAnalytics;
        this.actionContext = actionContext;
    }

    public static /* synthetic */ SDUIPassportAction copy$default(SDUIPassportAction sDUIPassportAction, SDUIAnalytics sDUIAnalytics, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIAnalytics = sDUIPassportAction.analytics;
        }
        if ((i14 & 2) != 0) {
            str = sDUIPassportAction.actionContext;
        }
        return sDUIPassportAction.copy(sDUIAnalytics, str);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getActionContext() {
        return this.actionContext;
    }

    @NotNull
    public final SDUIPassportAction copy(SDUIAnalytics analytics, @NotNull String actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        return new SDUIPassportAction(analytics, actionContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIPassportAction)) {
            return false;
        }
        SDUIPassportAction sDUIPassportAction = (SDUIPassportAction) other;
        return Intrinsics.m123810e(this.analytics, sDUIPassportAction.analytics) && Intrinsics.m123810e(this.actionContext, sDUIPassportAction.actionContext);
    }

    @NotNull
    public final String getActionContext() {
        return this.actionContext;
    }

    @Override // com.expedia.bookings.data.sdui.SDUIAction
    public SDUIAnalytics getAnalytics() {
        return this.analytics;
    }

    public int hashCode() {
        SDUIAnalytics sDUIAnalytics = this.analytics;
        return ((sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode()) * 31) + this.actionContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIPassportAction(analytics=" + this.analytics + ", actionContext=" + this.actionContext + ")";
    }
}
