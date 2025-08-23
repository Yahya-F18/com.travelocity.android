package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.action.NavigateToFlightsListingAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/Action;", "Lcom/expedia/bookings/androidcommon/action/NavigateToFlightsListingAction;", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "resource", "target", "clickAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "subscriptionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getResource", "getTarget", "getClickAnalytics", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getSubscriptionId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Action extends NavigateToFlightsListingAction {
    public static final int $stable = 8;

    @NotNull
    private final String accessibility;
    private final SDUIAnalytics clickAnalytics;

    @NotNull
    private final String resource;

    @NotNull
    private final String subscriptionId;

    @NotNull
    private final String target;

    public Action(@NotNull String accessibility, @NotNull String resource, @NotNull String target, SDUIAnalytics sDUIAnalytics, @NotNull String subscriptionId) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        this.accessibility = accessibility;
        this.resource = resource;
        this.target = target;
        this.clickAnalytics = sDUIAnalytics;
        this.subscriptionId = subscriptionId;
    }

    public static /* synthetic */ Action copy$default(Action action, String str, String str2, String str3, SDUIAnalytics sDUIAnalytics, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = action.accessibility;
        }
        if ((i14 & 2) != 0) {
            str2 = action.resource;
        }
        if ((i14 & 4) != 0) {
            str3 = action.target;
        }
        if ((i14 & 8) != 0) {
            sDUIAnalytics = action.clickAnalytics;
        }
        if ((i14 & 16) != 0) {
            str4 = action.subscriptionId;
        }
        String str5 = str4;
        String str6 = str3;
        return action.copy(str, str2, str6, sDUIAnalytics, str5);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    public final Action copy(@NotNull String accessibility, @NotNull String resource, @NotNull String target, SDUIAnalytics clickAnalytics, @NotNull String subscriptionId) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        return new Action(accessibility, resource, target, clickAnalytics, subscriptionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return Intrinsics.m123810e(this.accessibility, action.accessibility) && Intrinsics.m123810e(this.resource, action.resource) && Intrinsics.m123810e(this.target, action.target) && Intrinsics.m123810e(this.clickAnalytics, action.clickAnalytics) && Intrinsics.m123810e(this.subscriptionId, action.subscriptionId);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    public final SDUIAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    public final String getResource() {
        return this.resource;
    }

    @Override // com.expedia.bookings.androidcommon.action.NavigateToFlightsListingAction
    @NotNull
    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    public final String getTarget() {
        return this.target;
    }

    public int hashCode() {
        int iHashCode = ((((this.accessibility.hashCode() * 31) + this.resource.hashCode()) * 31) + this.target.hashCode()) * 31;
        SDUIAnalytics sDUIAnalytics = this.clickAnalytics;
        return ((iHashCode + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode())) * 31) + this.subscriptionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "Action(accessibility=" + this.accessibility + ", resource=" + this.resource + ", target=" + this.target + ", clickAnalytics=" + this.clickAnalytics + ", subscriptionId=" + this.subscriptionId + ")";
    }
}
